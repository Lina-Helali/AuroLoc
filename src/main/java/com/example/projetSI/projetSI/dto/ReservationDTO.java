package com.example.projetSI.projetSI.dto;

import com.example.projetSI.projetSI.domain.StatutReservation;

import java.time.LocalDate;

public record ReservationDTO(Long idReservation, LocalDate dateDebut, LocalDate dateFin,
                             StatutReservation statut, Long clientId, Long vehiculeId) {}