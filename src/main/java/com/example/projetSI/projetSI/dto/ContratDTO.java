package com.example.projetSI.projetSI.dto;

import java.time.LocalDate;

public record ContratDTO(Long idContrat, LocalDate dateSignature, Double montantTotal,
                         Boolean valide, Long reservationId) {}