package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.CategorieVehicule;
import com.example.projetSI.projetSI.domain.StatutVehicule;
import com.example.projetSI.projetSI.domain.Vehicule;

import java.math.BigDecimal;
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
    Vehicule ajouter(Vehicule vehicule);
    double calculerTarif(Vehicule vehicule, int nombreJours);
    double calculerTarif(Long vehiculeId, int nombreJours, String typeTarif);

    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);
    List<Vehicule> rechercherParStatut(StatutVehicule statut);
    List<Vehicule> rechercherMarqueContenant(String marque);
    List<Vehicule> rechercherModeleCommencant(String modele);
    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);
    List<Vehicule> rechercherTarifInferieur(BigDecimal tarif);
    List<Vehicule> rechercherTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> rechercherMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> rechercherCategorieOuCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);
    List<Vehicule> rechercherMarqueEtTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> rechercherDisponiblesTrieesParTarif();
    List<Vehicule> rechercherTousTriesParTarifDesc();

    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();
}