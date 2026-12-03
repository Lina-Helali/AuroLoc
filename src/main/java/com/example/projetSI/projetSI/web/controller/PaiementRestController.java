package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Paiement;
import com.example.projetSI.projetSI.dto.PaiementDTO;
import com.example.projetSI.projetSI.mapper.PaiementMapper;
import com.example.projetSI.projetSI.service.IContratService;
import com.example.projetSI.projetSI.service.IPaiementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Gestion Paiements", description = "Gestion des operations CRUD pour l'entite Paiement")
@RestController
@AllArgsConstructor
@RequestMapping("/paiement")
public class PaiementRestController {

    private final IPaiementService paiementService;
    private final PaiementMapper paiementMapper;
    private final IContratService contratService;

    @Operation(summary = "Recuperer tous les paiements", description = "Permet de recuperer la liste complete de toutes les entites Paiement en base de donnees")
    @GetMapping({"/retrieve-all-paiements", ""})
    public List<PaiementDTO> getPaiements() {
        return paiementMapper.toDtoList(paiementService.retrieveAllPaiements());
    }

    @Operation(summary = "Recuperer un(e) paiement par son identifiant", description = "Permet de recuperer un(e) Paiement grace a son ID unique")
    @GetMapping({"/retrieve-paiement/{paiement-id}", "/{paiement-id}"})
    public PaiementDTO retrievePaiement(@PathVariable("paiement-id") Long paiementId) {
        return paiementMapper.toDto(paiementService.retrievePaiement(paiementId));
    }

    @Operation(summary = "Ajouter un(e) nouveau(elle) paiement", description = "Permet d'ajouter et d'enregistrer un(e) nouvel(le) Paiement dans la base")
    @PostMapping({"/add-paiement", ""})
    public PaiementDTO addPaiement(@RequestBody PaiementDTO dto) {
        Paiement paiement = paiementMapper.toEntity(dto);
        linkRelations(dto, paiement);
        return paiementMapper.toDto(paiementService.addPaiement(paiement));
    }

    @Operation(summary = "Modifier un(e) paiement", description = "Permet de mettre a jour les informations d'un(e) Paiement existant(e)")
    @PutMapping({"/modify-paiement", ""})
    public PaiementDTO modifyPaiement(@RequestBody PaiementDTO dto) {
        Paiement existing = paiementService.retrievePaiement(dto.idPaiement());
        paiementMapper.updateEntity(dto, existing);
        linkRelations(dto, existing);
        return paiementMapper.toDto(paiementService.modifyPaiement(existing));
    }

    @Operation(summary = "Supprimer un(e) paiement par son identifiant", description = "Permet de supprimer un(e) Paiement de la base a partir de son ID")
    @DeleteMapping({"/remove-paiement/{paiement-id}", "/{paiement-id}"})
    public void removePaiement(@PathVariable("paiement-id") Long paiementId) {
        paiementService.removePaiement(paiementId);
    }

    @Operation(summary = "Supprimer un(e) paiement via parametre de requete", description = "Suppression alternative par Query Param (ex: ?paiementId=1)")
    @DeleteMapping("/remove-paiement")
    public void removePaiementByParam(@RequestParam(value = "paiementId", required = false) Long paramId,
                                 @RequestParam(value = "paiement-id", required = false) Long pathParamId,
                                 @RequestParam(value = "id", required = false) Long genericId) {
        Optional.ofNullable(paramId)
                .or(() -> Optional.ofNullable(pathParamId))
                .or(() -> Optional.ofNullable(genericId))
                .ifPresent(paiementService::removePaiement);
    }

    private void linkRelations(PaiementDTO dto, Paiement paiement) {
        if (dto.contratId() != null) {
            paiement.setContrat(contratService.retrieveContrat(dto.contratId()));
        }
    }
}
