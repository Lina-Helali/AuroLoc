package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.dto.VehiculeDTO;
import com.example.projetSI.projetSI.mapper.VehiculeMapper;
import com.example.projetSI.projetSI.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Gestion Véhicules", description = "Gestion des operations CRUD et calculs tarifaires pour les Vehicules")
@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @Operation(summary = "Recuperer tous les vehicules", description = "Permet de recuperer la liste complete de toutes les entites Vehicule en base de donnees")
    @GetMapping({"/retrieve-all-vehicules", ""})
    public List<VehiculeDTO> getVehicules() {
        return vehiculeMapper.toDtoList(vehiculeService.retrieveAllVehicules());
    }

    @Operation(summary = "Recuperer un(e) vehicule par son identifiant", description = "Permet de recuperer un(e) Vehicule grace a son ID unique")
    @GetMapping({"/retrieve-vehicule/{vehicule-id}", "/{vehicule-id}"})
    public VehiculeDTO retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeMapper.toDto(vehiculeService.retrieveVehicule(vehiculeId));
    }

    @Operation(summary = "Ajouter un(e) nouveau(elle) vehicule (SRP refactorise)", description = "Permet d'ajouter et d'enregistrer un(e) nouvel(le) Vehicule avec validation SRP et journalisation")
    @PostMapping({"/add-vehicule", "/ajouter", ""})
    public VehiculeDTO addVehicule(@RequestBody VehiculeDTO dto) {
        Vehicule saved = vehiculeService.ajouter(vehiculeMapper.toEntity(dto));
        if (dto.agenceId() != null) {
            saved = vehiculeService.affecterVehicule(saved.getIdVehicule(), dto.agenceId());
        }
        return vehiculeMapper.toDto(saved);
    }

    @Operation(summary = "Modifier un(e) vehicule", description = "Permet de mettre a jour les informations d'un(e) Vehicule existant(e)")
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

    @Operation(summary = "Supprimer un(e) vehicule par son identifiant", description = "Permet de supprimer un(e) Vehicule de la base a partir de son ID")
    @DeleteMapping({"/remove-vehicule/{vehicule-id}", "/{vehicule-id}"})
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.removeVehicule(vehiculeId);
    }

    @Operation(summary = "Calculer le tarif d'une location (GoF Strategy)", description = "Calcule le prix selon la politique tarifaire demandee (standard, weekend, longueDuree, entreprise)")
    @GetMapping("/{vehicule-id}/calculer-tarif")
    public double calculerTarifVehicule(
            @PathVariable("vehicule-id") Long vehiculeId,
            @RequestParam int jours,
            @RequestParam(defaultValue = "standard") String typeTarif) {
        return vehiculeService.calculerTarif(vehiculeId, jours, typeTarif);
    }

    @Operation(
            summary = "Affecter un véhicule à une agence",
            description = "Affecte un véhicule à une agence"
    )
    @PutMapping("/affecter-vehicule/{vehicule-id}/agence/{agence-id}")
    public VehiculeDTO affecterVehicule(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("agence-id") Long agenceId) {
        return vehiculeMapper.toDto(vehiculeService.affecterVehicule(vehiculeId, agenceId));
    }

    @Operation(
            summary = "Désaffecter un véhicule d'une agence",
            description = "Retire le véhicule de son agence actuelle"
    )
    @PutMapping("/desaffecter-vehicule/{vehicule-id}")
    public VehiculeDTO desaffecterVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeMapper.toDto(vehiculeService.desaffecterVehicule(vehiculeId));
    }

    @Operation(
            summary = "Affecter un équipement à un véhicule",
            description = "Ajoute un équipement à la liste des équipements du véhicule"
    )
    @PutMapping("/affecter-equipement/{vehicule-id}/equipement/{equipement-id}")
    public VehiculeDTO affecterEquipement(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("equipement-id") Long equipementId) {
        return vehiculeMapper.toDto(vehiculeService.affecterEquipement(vehiculeId, equipementId));
    }

    @Operation(
            summary = "Désaffecter un équipement d'un véhicule",
            description = "Retire un équipement de la liste des équipements du véhicule"
    )
    @PutMapping("/desaffecter-equipement/{vehicule-id}/equipement/{equipement-id}")
    public VehiculeDTO desaffecterEquipement(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("equipement-id") Long equipementId) {
        return vehiculeMapper.toDto(vehiculeService.desaffecterEquipement(vehiculeId, equipementId));
    }
}
