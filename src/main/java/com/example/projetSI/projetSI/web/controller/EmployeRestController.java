package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Employe;
import com.example.projetSI.projetSI.dto.EmployeDTO;
import com.example.projetSI.projetSI.mapper.EmployeMapper;
import com.example.projetSI.projetSI.service.IEmployeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Gestion Employés", description = "Gestion des operations CRUD pour l'entite Employe")
@RestController
@AllArgsConstructor
@RequestMapping("/employe")
public class EmployeRestController {

    private final IEmployeService employeService;
    private final EmployeMapper employeMapper;

    @Operation(summary = "Recuperer tous les employes", description = "Permet de recuperer la liste complete de toutes les entites Employe en base de donnees")
    @GetMapping({"/retrieve-all-employes", ""})
    public List<EmployeDTO> getEmployes() {
        return employeMapper.toDtoList(employeService.retrieveAllEmployes());
    }

    @Operation(summary = "Recuperer un(e) employe par son identifiant", description = "Permet de recuperer un(e) Employe grace a son ID unique")
    @GetMapping({"/retrieve-employe/{employe-id}", "/{employe-id}"})
    public EmployeDTO retrieveEmploye(@PathVariable("employe-id") Long employeId) {
        return employeMapper.toDto(employeService.retrieveEmploye(employeId));
    }

    @Operation(summary = "Ajouter un(e) nouveau(elle) employe", description = "Permet d'ajouter et d'enregistrer un(e) nouvel(le) Employe dans la base")
    @PostMapping({"/add-employe", ""})
    public EmployeDTO addEmploye(@RequestBody EmployeDTO dto) {
        Employe saved = employeService.addEmploye(employeMapper.toEntity(dto));
        if (dto.agenceId() != null) {
            saved = employeService.affecterEmploye(saved.getIdEmploye(), dto.agenceId());
        }
        return employeMapper.toDto(saved);
    }

    @Operation(summary = "Modifier un(e) employe", description = "Permet de mettre a jour les informations d'un(e) Employe existant(e)")
    @PutMapping({"/modify-employe", ""})
    public EmployeDTO modifyEmploye(@RequestBody EmployeDTO dto) {
        Employe existing = employeService.retrieveEmploye(dto.idEmploye());
        employeMapper.updateEntity(dto, existing);
        Employe saved = employeService.modifyEmploye(existing);
        if (dto.agenceId() != null) {
            saved = employeService.affecterEmploye(saved.getIdEmploye(), dto.agenceId());
        }
        return employeMapper.toDto(saved);
    }

    @Operation(summary = "Supprimer un(e) employe par son identifiant", description = "Permet de supprimer un(e) Employe de la base a partir de son ID")
    @DeleteMapping({"/remove-employe/{employe-id}", "/{employe-id}"})
    public void removeEmploye(@PathVariable("employe-id") Long employeId) {
        employeService.removeEmploye(employeId);
    }

    @Operation(summary = "Supprimer un(e) employe via parametre de requete", description = "Suppression alternative par Query Param (ex: ?employeId=1)")
    @DeleteMapping("/remove-employe")
    public void removeEmployeByParam(@RequestParam(value = "employeId", required = false) Long paramId,
                                     @RequestParam(value = "employe-id", required = false) Long pathParamId,
                                     @RequestParam(value = "id", required = false) Long genericId) {
        Optional.ofNullable(paramId)
                .or(() -> Optional.ofNullable(pathParamId))
                .or(() -> Optional.ofNullable(genericId))
                .ifPresent(employeService::removeEmploye);
    }

    @Operation(
            summary = "Désaffecter un employé",
            description = "Retire l'employé de son agence actuelle"
    )
    @PutMapping("/desaffecter-employe/{employe-id}")
    public EmployeDTO desaffecterEmploye(@PathVariable("employe-id") Long employeId) {
        return employeMapper.toDto(employeService.desaffecterEmploye(employeId));
    }

    @Operation(
            summary = "Affecter un employé à une agence",
            description = "Affecte un employé à une agence"
    )
    @PutMapping("/affecter-employe/{employe-id}/agence/{agence-id}")
    public EmployeDTO affecterEmploye(
            @PathVariable("employe-id") Long employeId,
            @PathVariable("agence-id") Long agenceId) {
        return employeMapper.toDto(employeService.affecterEmploye(employeId, agenceId));
    }
}
