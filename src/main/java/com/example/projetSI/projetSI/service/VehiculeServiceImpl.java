package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.repository.VehiculeRepository;
import com.example.projetSI.projetSI.service.log.JournalisationService;
import com.example.projetSI.projetSI.service.strategy.TarificationService;
import com.example.projetSI.projetSI.service.validator.VehiculeValidator;
import com.example.projetSI.projetSI.exception.ResourceNotFoundException;
import com.example.projetSI.projetSI.service.isp.IVehiculeConsultationService;
import com.example.projetSI.projetSI.service.isp.IVehiculeOperationsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.projetSI.projetSI.domain.Agence;
import com.example.projetSI.projetSI.repository.AgenceRepository;
import com.example.projetSI.projetSI.domain.Equipement;
import com.example.projetSI.projetSI.repository.EquipementRepository;

import java.util.List;

/**
 * Application de SRP et DIP :
 * - VehiculeRepository (DIP) : abstraction injectee par Spring (pas de creation directe de persistance)
 * - VehiculeValidator (SRP) : validation des regles metier deleguee
 * - JournalisationService (SRP + DIP) : journalisation applicative deleguee
 * - TarificationService (Strategy + OCP) : calcul tarifaire extensible sans modifier cette classe
 */
@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService,
        IVehiculeConsultationService, IVehiculeOperationsService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final VehiculeValidator vehiculeValidator;
    private final JournalisationService journalisationService;
    private final TarificationService tarificationService;
    private final EquipementRepository equipementRepository;

    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule retrieveVehicule(Long vehiculeId) {
        return vehiculeRepository.findById(vehiculeId).orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable"));
    }

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return ajouter(vehicule);
    }

    @Override
    public Vehicule modifyVehicule(Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        journalisationService.journaliser("Modification du véhicule ID: " + vehicule.getIdVehicule());
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void removeVehicule(Long vehiculeId) {
        journalisationService.journaliser("Suppression du véhicule ID: " + vehiculeId);
        vehiculeRepository.deleteById(vehiculeId);
    }

    @Override
    public Vehicule ajouter(Vehicule vehicule) {
        // 1. Delegation de la validation (SRP)
        vehiculeValidator.valider(vehicule);

        // 2. Delegation de la journalisation (SRP)
        journalisationService.journaliser("Ajout du véhicule : " + vehicule.getImmatriculation() + " (" + vehicule.getMarque() + " " + vehicule.getModele() + ")");

        // 3. Persistance deleguee au repository (DIP)
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public double calculerTarif(Vehicule vehicule, int nombreJours) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le véhicule ne peut pas être null");
        }
        double tarif = vehicule.getTarifJournalier() != null ? vehicule.getTarifJournalier().doubleValue() : 0.0;
        return tarificationService.calculer("standard", tarif, nombreJours);
    }

    @Override
    public double calculerTarif(Long vehiculeId, int nombreJours, String typeTarif) {
        Vehicule v = retrieveVehicule(vehiculeId);
        double tarif = v.getTarifJournalier() != null ? v.getTarifJournalier().doubleValue() : 0.0;
        return tarificationService.calculer(typeTarif, tarif, nombreJours);
    }

    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable"));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable"));

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule desaffecterVehicule(Long idVehicule) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable"));
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Équipement introuvable"));

        vehicule.getEquipements().add(equipement);

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Équipement introuvable"));

        vehicule.getEquipements().remove(equipement);

        return vehiculeRepository.save(vehicule);
    }

    // ---- ISP : implementation des interfaces dediees (consultation / operations) ----

    @Override
    public Vehicule consulter(Long id) {
        return retrieveVehicule(id);
    }

    @Override
    public List<Vehicule> consulterTous() {
        return retrieveAllVehicules();
    }

    @Override
    public Vehicule modifier(Long id, Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return modifyVehicule(vehicule);
    }

    @Override
    public void supprimer(Long id) {
        removeVehicule(id);
    }
}
