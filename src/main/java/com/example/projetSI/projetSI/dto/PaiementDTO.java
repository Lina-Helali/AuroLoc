package com.example.projetSI.projetSI.dto;

import com.example.projetSI.projetSI.domain.ModePaiement;

import java.time.LocalDate;

public record PaiementDTO(Long idPaiement, Double montant, LocalDate datePaiement,
                          ModePaiement modePaiement, Long contratId) {}