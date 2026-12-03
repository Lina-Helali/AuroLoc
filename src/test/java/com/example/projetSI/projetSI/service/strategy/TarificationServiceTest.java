package com.example.projetSI.projetSI.service.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test du patron Strategy : chaque politique tarifaire donne le bon montant
 * et le service choisit la bonne strategie sans condition if/else.
 */
class TarificationServiceTest {

    private TarificationService service;

    @BeforeEach
    void setUp() {
        service = new TarificationService(Map.of(
                "standard", new TarificationStandard(),
                "weekend", new TarificationWeekend(),
                "longueDuree", new TarificationLongueDuree(),
                "entreprise", new TarificationEntreprise()));
    }

    @Test
    void standard_multiplieTarifParJours() {
        assertEquals(300.0, service.calculer("standard", 100.0, 3), 0.001);
    }

    @Test
    void weekend_appliqueReductionDe10Pourcent() {
        assertEquals(270.0, service.calculer("weekend", 100.0, 3), 0.001);
    }

    @Test
    void entreprise_appliqueReductionDe15Pourcent() {
        assertEquals(255.0, service.calculer("entreprise", 100.0, 3), 0.001);
    }

    @Test
    void longueDuree_appliqueReductionDe20Pourcent() {
        assertEquals(240.0, service.calculer("longueDuree", 100.0, 3), 0.001);
    }

    @Test
    void typeInsensibleALaCasse() {
        assertEquals(270.0, service.calculer("WEEKEND", 100.0, 3), 0.001);
        assertEquals(240.0, service.calculer("LONGUEDUREE", 100.0, 3), 0.001);
    }

    @Test
    void typeNulOuVide_utiliseLeTarifStandard() {
        assertEquals(300.0, service.calculer(null, 100.0, 3), 0.001);
        assertEquals(300.0, service.calculer("   ", 100.0, 3), 0.001);
    }

    @Test
    void nombreDeJoursInvalide_leveUneException() {
        assertThrows(IllegalArgumentException.class, () -> service.calculer("standard", 100.0, 0));
    }

    @Test
    void tarifInvalide_leveUneException() {
        assertThrows(IllegalArgumentException.class, () -> service.calculer("standard", 0.0, 3));
    }

    @Test
    void typeInconnu_leveUneException() {
        assertThrows(IllegalArgumentException.class, () -> service.calculer("inconnu", 100.0, 3));
    }

    @Test
    void getTypesDisponibles_listeToutesLesStrategies() {
        assertEquals(4, service.getTypesDisponibles().size());
        assertTrue(service.getTypesDisponibles().contains("weekend"));
    }
}
