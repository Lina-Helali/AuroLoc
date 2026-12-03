package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.CategorieVehicule;
import com.example.projetSI.projetSI.domain.StatutVehicule;
import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.dto.VehiculeDTO;
import com.example.projetSI.projetSI.mapper.VehiculeMapper;
import com.example.projetSI.projetSI.service.IVehiculeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Gestion Véhicules")
@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @GetMapping({"/retrieve-all-vehicules", ""})
    public List<VehiculeDTO> getVehicules() {
        return vehiculeMapper.toDtoList(vehiculeService.retrieveAllVehicules());
    }

    @GetMapping({"/retrieve-vehicule/{vehicule-id}", "/{vehicule-id}"})
    public VehiculeDTO retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeMapper.toDto(vehiculeService.retrieveVehicule(vehiculeId));
    }

    @PostMapping({"/add-vehicule", "/ajouter", ""})
    public VehiculeDTO addVehicule(@RequestBody VehiculeDTO dto) {
        Vehicule saved = vehiculeService.ajouter(vehiculeMapper.toEntity(dto));
        if (dto.agenceId() != null) {
            saved = vehiculeService.affecterVehicule(saved.getIdVehicule(), dto.agenceId());
        }
        return vehiculeMapper.toDto(saved);
    }

    @PutMapping({"/modify-vehicule", ""})
    public VehiculeDTO modifyVehicule(@RequestBody VehiculeDTO dto) {
        Vehicule existing = vehiculeService.retrieveVehicule(dto.idVehicule());
        vehiculeMapper.updateEntity(dto, existing);
        Vehicule saved = vehiculeService.modifyVehicule(existing);
        if (dto.agenceId() != null) {
            saved = vehiculeService.affecterVehicule(saved.getIdVehicule(), dto.agenceId());
        }
        return vehiculeMapper.toDto(saved);
    }

    @DeleteMapping({"/remove-vehicule/{vehicule-id}", "/{vehicule-id}"})
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.removeVehicule(vehiculeId);
    }

    @GetMapping("/{vehicule-id}/calculer-tarif")
    public double calculerTarifVehicule(
            @PathVariable("vehicule-id") Long vehiculeId,
            @RequestParam int jours,
            @RequestParam(defaultValue = "standard") String typeTarif) {
        return vehiculeService.calculerTarif(vehiculeId, jours, typeTarif);
    }

    @PutMapping("/affecter-vehicule/{vehicule-id}/agence/{agence-id}")
    public VehiculeDTO affecterVehicule(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("agence-id") Long agenceId) {
        return vehiculeMapper.toDto(vehiculeService.affecterVehicule(vehiculeId, agenceId));
    }

    @PutMapping("/desaffecter-vehicule/{vehicule-id}")
    public VehiculeDTO desaffecterVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeMapper.toDto(vehiculeService.desaffecterVehicule(vehiculeId));
    }

    @PutMapping("/affecter-equipement/{vehicule-id}/equipement/{equipement-id}")
    public VehiculeDTO affecterEquipement(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("equipement-id") Long equipementId) {
        return vehiculeMapper.toDto(vehiculeService.affecterEquipement(vehiculeId, equipementId));
    }

    @PutMapping("/desaffecter-equipement/{vehicule-id}/equipement/{equipement-id}")
    public VehiculeDTO desaffecterEquipement(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("equipement-id") Long equipementId) {
        return vehiculeMapper.toDto(vehiculeService.desaffecterEquipement(vehiculeId, equipementId));
    }

    @GetMapping("/recherche/marque")
    public List<VehiculeDTO> rechercherParMarque(@RequestParam String marque) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherParMarque(marque));
    }

    @GetMapping("/recherche/categorie")
    public List<VehiculeDTO> rechercherParCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherParCategorie(categorie));
    }

    @GetMapping("/recherche/statut")
    public List<VehiculeDTO> rechercherParStatut(@RequestParam StatutVehicule statut) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherParStatut(statut));
    }

    @GetMapping("/recherche/marque-contient")
    public List<VehiculeDTO> rechercherMarqueContenant(@RequestParam String marque) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherMarqueContenant(marque));
    }

    @GetMapping("/recherche/modele-commence")
    public List<VehiculeDTO> rechercherModeleCommencant(@RequestParam String modele) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherModeleCommencant(modele));
    }

    @GetMapping("/recherche/tarif-superieur")
    public List<VehiculeDTO> rechercherTarifSuperieur(@RequestParam BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherTarifSuperieur(tarif));
    }

    @GetMapping("/recherche/tarif-inferieur")
    public List<VehiculeDTO> rechercherTarifInferieur(@RequestParam BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherTarifInferieur(tarif));
    }

    @GetMapping("/recherche/tarif-superieur-ou-egal")
    public List<VehiculeDTO> rechercherTarifSuperieurOuEgal(@RequestParam BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherTarifSuperieurOuEgal(tarif));
    }

    @GetMapping("/recherche/marque-et-statut")
    public List<VehiculeDTO> rechercherMarqueEtStatut(
            @RequestParam String marque,
            @RequestParam StatutVehicule statut) {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherMarqueEtStatut(marque, statut));
    }

    @GetMapping("/recherche/categories")
    public List<VehiculeDTO> rechercherCategorieOuCategorie(
            @RequestParam CategorieVehicule categorie1,
            @RequestParam CategorieVehicule categorie2) {
        return vehiculeMapper.toDtoList(
                vehiculeService.rechercherCategorieOuCategorie(categorie1, categorie2));
    }

    @GetMapping("/recherche/marque-et-tarif")
    public List<VehiculeDTO> rechercherMarqueEtTarifInferieur(
            @RequestParam String marque,
            @RequestParam BigDecimal tarif) {
        return vehiculeMapper.toDtoList(
                vehiculeService.rechercherMarqueEtTarifInferieur(marque, tarif));
    }

    @GetMapping("/recherche/disponibles-triees")
    public List<VehiculeDTO> rechercherDisponiblesTrieesParTarif() {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherDisponiblesTrieesParTarif());
    }

    @GetMapping("/recherche/tarif-desc")
    public List<VehiculeDTO> rechercherTousTriesParTarifDesc() {
        return vehiculeMapper.toDtoList(vehiculeService.rechercherTousTriesParTarifDesc());
    }

    @GetMapping("/agence/{idAgence}")
    public List<VehiculeDTO> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeMapper.toDtoList(vehiculeService.getVehiculesByAgence(idAgence));
    }

    @GetMapping("/count-by-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}