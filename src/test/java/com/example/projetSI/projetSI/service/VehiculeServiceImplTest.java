package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Agence;
import com.example.projetSI.projetSI.domain.Equipement;
import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.exception.ResourceNotFoundException;
import com.example.projetSI.projetSI.repository.AgenceRepository;
import com.example.projetSI.projetSI.repository.EquipementRepository;
import com.example.projetSI.projetSI.repository.VehiculeRepository;
import com.example.projetSI.projetSI.service.log.JournalisationService;
import com.example.projetSI.projetSI.service.strategy.TarificationService;
import com.example.projetSI.projetSI.service.validator.VehiculeValidator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Tests de l'affectation / desaffectation (agence, equipements),
 * du calcul de tarif (Strategy) et des interfaces ISP.
 */
@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private VehiculeRepository vehiculeRepository;

    @Mock
    private AgenceRepository agenceRepository;

    @Mock
    private VehiculeValidator vehiculeValidator;

    @Mock
    private JournalisationService journalisationService;

    @Mock
    private TarificationService tarificationService;

    @Mock
    private EquipementRepository equipementRepository;

    @InjectMocks
    private VehiculeServiceImpl vehiculeService;

    private Vehicule vehicule(Long id) {
        Vehicule v = new Vehicule();
        v.setIdVehicule(id);
        v.setTarifJournalier(new BigDecimal("50.00"));
        return v;
    }

    @Test
    void affecterVehicule_associeLeVehiculeALAgence() {
        Vehicule v = vehicule(1L);
        Agence agence = new Agence();
        agence.setIdAgence(2L);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(agence));
        when(vehiculeRepository.save(any(Vehicule.class))).thenAnswer(inv -> inv.getArgument(0));

        Vehicule result = vehiculeService.affecterVehicule(1L, 2L);

        assertSame(agence, result.getAgence());
    }

    @Test
    void desaffecterVehicule_retireLAgence() {
        Vehicule v = vehicule(1L);
        v.setAgence(new Agence());
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(vehiculeRepository.save(any(Vehicule.class))).thenAnswer(inv -> inv.getArgument(0));

        Vehicule result = vehiculeService.desaffecterVehicule(1L);

        assertNull(result.getAgence());
    }

    @Test
    void affecterEquipement_ajouteLEquipement() {
        Vehicule v = vehicule(1L);
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(5L);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(5L)).thenReturn(Optional.of(equipement));
        when(vehiculeRepository.save(any(Vehicule.class))).thenAnswer(inv -> inv.getArgument(0));

        Vehicule result = vehiculeService.affecterEquipement(1L, 5L);

        assertTrue(result.getEquipements().contains(equipement));
    }

    @Test
    void desaffecterEquipement_retireLEquipement() {
        Vehicule v = vehicule(1L);
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(5L);
        v.getEquipements().add(equipement);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(5L)).thenReturn(Optional.of(equipement));
        when(vehiculeRepository.save(any(Vehicule.class))).thenAnswer(inv -> inv.getArgument(0));

        Vehicule result = vehiculeService.desaffecterEquipement(1L, 5L);

        assertTrue(result.getEquipements().isEmpty());
    }

    @Test
    void affecterVehicule_vehiculeInconnu_leveUneException() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.affecterVehicule(99L, 2L));
    }

    @Test
    void calculerTarif_deleguealaStrategie() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule(1L)));
        when(tarificationService.calculer("weekend", 50.0, 3)).thenReturn(135.0);

        assertEquals(135.0, vehiculeService.calculerTarif(1L, 3, "weekend"), 0.001);
    }

    @Test
    void calculerTarif_vehiculeInconnu_leveUneException() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.calculerTarif(99L, 3, "standard"));
    }

    @Test
    void consulter_interfaceIsp_retourneLeVehicule() {
        Vehicule v = vehicule(1L);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));

        assertSame(v, vehiculeService.consulter(1L));
    }
}
