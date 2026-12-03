
package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Agence;
import com.example.projetSI.projetSI.dto.AgenceDTO;
import com.example.projetSI.projetSI.mapper.AgenceMapper;
import com.example.projetSI.projetSI.service.IAgenceService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Gestion Agences")
@RestController
@AllArgsConstructor
@RequestMapping("/agence")
public class AgenceRestController {

    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper;

    @GetMapping({"/retrieve-all-agences", ""})
    public List<AgenceDTO> getAgences() {
        return agenceMapper.toDtoList(agenceService.retrieveAllAgences());
    }

    @GetMapping({"/retrieve-agence/{agence-id}", "/{agence-id}"})
    public AgenceDTO retrieveAgence(@PathVariable("agence-id") Long agenceId) {
        return agenceMapper.toDto(agenceService.retrieveAgence(agenceId));
    }

    @PostMapping({"/add-agence", ""})
    public AgenceDTO addAgence(@RequestBody AgenceDTO dto) {
        Agence agence = agenceMapper.toEntity(dto);
        return agenceMapper.toDto(agenceService.addAgence(agence));
    }

    @PutMapping({"/modify-agence", ""})
    public AgenceDTO modifyAgence(@RequestBody AgenceDTO dto) {
        Agence existing = agenceService.retrieveAgence(dto.idAgence());
        agenceMapper.updateEntity(dto, existing);
        return agenceMapper.toDto(agenceService.modifyAgence(existing));
    }

    @DeleteMapping({"/remove-agence/{agence-id}", "/{agence-id}"})
    public void removeAgence(@PathVariable("agence-id") Long agenceId) {
        agenceService.removeAgence(agenceId);
    }

    @DeleteMapping("/remove-agence")
    public void removeAgenceByParam(
            @RequestParam(value = "agenceId", required = false) Long paramId,
            @RequestParam(value = "agence-id", required = false) Long pathParamId,
            @RequestParam(value = "id", required = false) Long genericId) {
        Optional.ofNullable(paramId)
                .or(() -> Optional.ofNullable(pathParamId))
                .or(() -> Optional.ofNullable(genericId))
                .ifPresent(agenceService::removeAgence);
    }

    @GetMapping("/recherche/ville")
    public List<AgenceDTO> rechercherParVille(@RequestParam String ville) {
        return agenceMapper.toDtoList(agenceService.rechercherParVille(ville));
    }

    @GetMapping("/recherche/nom-termine")
    public List<AgenceDTO> rechercherNomTerminantPar(@RequestParam String nom) {
        return agenceMapper.toDtoList(agenceService.rechercherNomTerminantPar(nom));
    }
}
