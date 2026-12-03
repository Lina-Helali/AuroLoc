package com.example.projetSI.projetSI.dto;

import com.example.projetSI.projetSI.domain.RoleEmploye;

public record EmployeDTO(Long idEmploye, String nom, String prenom, RoleEmploye role, Long agenceId) {}