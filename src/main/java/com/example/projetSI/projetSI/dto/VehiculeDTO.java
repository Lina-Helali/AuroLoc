package com.example.projetSI.projetSI.dto;

import com.example.projetSI.projetSI.domain.CategorieVehicule;
import com.example.projetSI.projetSI.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeDTO(Long idVehicule, String immatriculation, String marque, String modele,
                          CategorieVehicule categorie, BigDecimal tarifJournalier,
                          StatutVehicule statut, Long agenceId, List<EquipmentDTO> equipements) {}