package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Vehicule;
import java.util.List;

public interface IVehiculeService {
    List<Vehicule> retrieveAllVehicules();
    Vehicule retrieveVehicule(Long vehiculeId);
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule modifyVehicule(Vehicule vehicule);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule desaffecterVehicule(Long idVehicule);
    void removeVehicule(Long vehiculeId);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Methode refactorisee appliquant SRP et DIP
    Vehicule ajouter(Vehicule vehicule);

    // Methode utilisant le patron GoF Strategy et OCP
    double calculerTarif(Vehicule vehicule, int nombreJours);
    double calculerTarif(Long vehiculeId, int nombreJours, String typeTarif);
}
