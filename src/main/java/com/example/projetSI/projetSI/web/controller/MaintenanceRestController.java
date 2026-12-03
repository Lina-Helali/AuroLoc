package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Maintenance;
import com.example.projetSI.projetSI.dto.MaintenanceDTO;
import com.example.projetSI.projetSI.mapper.MaintenanceMapper;
import com.example.projetSI.projetSI.service.IMaintenanceService;
import com.example.projetSI.projetSI.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Gestion Maintenances", description = "Gestion des operations CRUD pour l'entite Maintenance")
@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;
    private final MaintenanceMapper maintenanceMapper;
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Recuperer tous les maintenances", description = "Permet de recuperer la liste complete de toutes les entites Maintenance en base de donnees")
    @GetMapping({"/retrieve-all-maintenances", ""})
    public List<MaintenanceDTO> getMaintenances() {
        return maintenanceMapper.toDtoList(maintenanceService.retrieveAllMaintenances());
    }

    @Operation(summary = "Recuperer un(e) maintenance par son identifiant", description = "Permet de recuperer un(e) Maintenance grace a son ID unique")
    @GetMapping({"/retrieve-maintenance/{maintenance-id}", "/{maintenance-id}"})
    public MaintenanceDTO retrieveMaintenance(@PathVariable("maintenance-id") Long maintenanceId) {
        return maintenanceMapper.toDto(maintenanceService.retrieveMaintenance(maintenanceId));
    }

    @Operation(summary = "Ajouter un(e) nouveau(elle) maintenance", description = "Permet d'ajouter et d'enregistrer un(e) nouvel(le) Maintenance dans la base")
    @PostMapping({"/add-maintenance", ""})
    public MaintenanceDTO addMaintenance(@RequestBody MaintenanceDTO dto) {
        Maintenance maintenance = maintenanceMapper.toEntity(dto);
        linkRelations(dto, maintenance);
        return maintenanceMapper.toDto(maintenanceService.addMaintenance(maintenance));
    }

    @Operation(summary = "Modifier un(e) maintenance", description = "Permet de mettre a jour les informations d'un(e) Maintenance existant(e)")
    @PutMapping({"/modify-maintenance", ""})
    public MaintenanceDTO modifyMaintenance(@RequestBody MaintenanceDTO dto) {
        Maintenance existing = maintenanceService.retrieveMaintenance(dto.idMaintenance());
        maintenanceMapper.updateEntity(dto, existing);
        linkRelations(dto, existing);
        return maintenanceMapper.toDto(maintenanceService.modifyMaintenance(existing));
    }

    @Operation(summary = "Supprimer un(e) maintenance par son identifiant", description = "Permet de supprimer un(e) Maintenance de la base a partir de son ID")
    @DeleteMapping({"/remove-maintenance/{maintenance-id}", "/{maintenance-id}"})
    public void removeMaintenance(@PathVariable("maintenance-id") Long maintenanceId) {
        maintenanceService.removeMaintenance(maintenanceId);
    }

    @Operation(summary = "Supprimer un(e) maintenance via parametre de requete", description = "Suppression alternative par Query Param (ex: ?maintenanceId=1)")
    @DeleteMapping("/remove-maintenance")
    public void removeMaintenanceByParam(@RequestParam(value = "maintenanceId", required = false) Long paramId,
                                 @RequestParam(value = "maintenance-id", required = false) Long pathParamId,
                                 @RequestParam(value = "id", required = false) Long genericId) {
        Optional.ofNullable(paramId)
                .or(() -> Optional.ofNullable(pathParamId))
                .or(() -> Optional.ofNullable(genericId))
                .ifPresent(maintenanceService::removeMaintenance);
    }

    private void linkRelations(MaintenanceDTO dto, Maintenance maintenance) {
        if (dto.vehiculeId() != null) {
            maintenance.setVehicule(vehiculeService.retrieveVehicule(dto.vehiculeId()));
        }
    }
}
