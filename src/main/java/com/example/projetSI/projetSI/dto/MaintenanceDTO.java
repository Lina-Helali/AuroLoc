package com.example.projetSI.projetSI.dto;

import java.time.LocalDate;

public record MaintenanceDTO(Long idMaintenance, LocalDate dateDebut, LocalDate dateFin,
                             String description, Long vehiculeId) {}