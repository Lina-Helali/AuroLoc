
package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Maintenance;
import com.example.projetSI.projetSI.dto.MaintenanceDTO;
import com.example.projetSI.projetSI.mapper.MaintenanceMapper;
import com.example.projetSI.projetSI.service.IMaintenanceService;
import com.example.projetSI.projetSI.service.IVehiculeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Tag(name = "Gestion Maintenances")
@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;
    private final MaintenanceMapper maintenanceMapper;
    private final IVehiculeService vehiculeService;

    @GetMapping({"/retrieve-all-maintenances", ""})
    public List<MaintenanceDTO> getMaintenances() {
        return maintenanceMapper.toDtoList(maintenanceService.retrieveAllMaintenances());
    }

    @GetMapping({"/retrieve-maintenance/{maintenance-id}", "/{maintenance-id}"})
    public MaintenanceDTO retrieveMaintenance(@PathVariable("maintenance-id") Long maintenanceId) {
        return maintenanceMapper.toDto(maintenanceService.retrieveMaintenance(maintenanceId));
    }

    @PostMapping({"/add-maintenance", ""})
    public MaintenanceDTO addMaintenance(@RequestBody MaintenanceDTO dto) {
        Maintenance maintenance = maintenanceMapper.toEntity(dto);
        linkRelations(dto, maintenance);
        return maintenanceMapper.toDto(maintenanceService.addMaintenance(maintenance));
    }

    @PutMapping({"/modify-maintenance", ""})
    public MaintenanceDTO modifyMaintenance(@RequestBody MaintenanceDTO dto) {
        Maintenance existing = maintenanceService.retrieveMaintenance(dto.idMaintenance());
        maintenanceMapper.updateEntity(dto, existing);
        linkRelations(dto, existing);
        return maintenanceMapper.toDto(maintenanceService.modifyMaintenance(existing));
    }

    @DeleteMapping({"/remove-maintenance/{maintenance-id}", "/{maintenance-id}"})
    public void removeMaintenance(@PathVariable("maintenance-id") Long maintenanceId) {
        maintenanceService.removeMaintenance(maintenanceId);
    }

    @DeleteMapping("/remove-maintenance")
    public void removeMaintenanceByParam(
            @RequestParam(value = "maintenanceId", required = false) Long paramId,
            @RequestParam(value = "maintenance-id", required = false) Long pathParamId,
            @RequestParam(value = "id", required = false) Long genericId) {
        Optional.ofNullable(paramId)
                .or(() -> Optional.ofNullable(pathParamId))
                .or(() -> Optional.ofNullable(genericId))
                .ifPresent(maintenanceService::removeMaintenance);
    }

    @GetMapping("/recherche/fin-entre")
    public List<MaintenanceDTO> rechercherFinEntre(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return maintenanceMapper.toDtoList(
                maintenanceService.rechercherFinEntre(dateDebut, dateFin));
    }

    private void linkRelations(MaintenanceDTO dto, Maintenance maintenance) {
        if (dto.vehiculeId() != null) {
            maintenance.setVehicule(vehiculeService.retrieveVehicule(dto.vehiculeId()));
        }
    }
}
