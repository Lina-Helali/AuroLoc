package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Contrat;
import com.example.projetSI.projetSI.dto.ContratDTO;
import com.example.projetSI.projetSI.mapper.ContractMapper;
import com.example.projetSI.projetSI.service.IContratService;
import com.example.projetSI.projetSI.service.IReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Gestion Contrats", description = "Gestion des operations CRUD pour l'entite Contrat")
@RestController
@AllArgsConstructor
@RequestMapping("/contrat")
public class ContratRestController {

    private final IContratService contratService;
    private final ContractMapper contratMapper;
    private final IReservationService reservationService;

    @Operation(summary = "Recuperer tous les contrats", description = "Permet de recuperer la liste complete de toutes les entites Contrat en base de donnees")
    @GetMapping({"/retrieve-all-contrats", ""})
    public List<ContratDTO> getContrats() {
        return contratMapper.toDtoList(contratService.retrieveAllContrats());
    }

    @Operation(summary = "Recuperer un(e) contrat par son identifiant", description = "Permet de recuperer un(e) Contrat grace a son ID unique")
    @GetMapping({"/retrieve-contrat/{contrat-id}", "/{contrat-id}"})
    public ContratDTO retrieveContrat(@PathVariable("contrat-id") Long contratId) {
        return contratMapper.toDto(contratService.retrieveContrat(contratId));
    }

    @Operation(summary = "Ajouter un(e) nouveau(elle) contrat", description = "Permet d'ajouter et d'enregistrer un(e) nouvel(le) Contrat dans la base")
    @PostMapping({"/add-contrat", ""})
    public ContratDTO addContrat(@RequestBody ContratDTO dto) {
        Contrat contrat = contratMapper.toEntity(dto);
        linkRelations(dto, contrat);
        return contratMapper.toDto(contratService.addContrat(contrat));
    }

    @Operation(summary = "Modifier un(e) contrat", description = "Permet de mettre a jour les informations d'un(e) Contrat existant(e)")
    @PutMapping({"/modify-contrat", ""})
    public ContratDTO modifyContrat(@RequestBody ContratDTO dto) {
        Contrat existing = contratService.retrieveContrat(dto.idContrat());
        contratMapper.updateEntity(dto, existing);
        linkRelations(dto, existing);
        return contratMapper.toDto(contratService.modifyContrat(existing));
    }

    @Operation(summary = "Supprimer un(e) contrat par son identifiant", description = "Permet de supprimer un(e) Contrat de la base a partir de son ID")
    @DeleteMapping({"/remove-contrat/{contrat-id}", "/{contrat-id}"})
    public void removeContrat(@PathVariable("contrat-id") Long contratId) {
        contratService.removeContrat(contratId);
    }

    @Operation(summary = "Supprimer un(e) contrat via parametre de requete", description = "Suppression alternative par Query Param (ex: ?contratId=1)")
    @DeleteMapping("/remove-contrat")
    public void removeContratByParam(@RequestParam(value = "contratId", required = false) Long paramId,
                                 @RequestParam(value = "contrat-id", required = false) Long pathParamId,
                                 @RequestParam(value = "id", required = false) Long genericId) {
        Optional.ofNullable(paramId)
                .or(() -> Optional.ofNullable(pathParamId))
                .or(() -> Optional.ofNullable(genericId))
                .ifPresent(contratService::removeContrat);
    }

    private void linkRelations(ContratDTO dto, Contrat contrat) {
        if (dto.reservationId() != null) {
            contrat.setReservation(reservationService.retrieveReservation(dto.reservationId()));
        }
    }
}
