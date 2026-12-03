package com.example.projetSI.projetSI.service.validator;

import com.example.projetSI.projetSI.domain.Vehicule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test du SRP : le validator ne fait que valider les regles metier d'un vehicule.
 */
class VehiculeValidatorTest {

    private VehiculeValidator validator;
    private Vehicule vehicule;

    @BeforeEach
    void setUp() {
        validator = new VehiculeValidator();
        vehicule = new Vehicule();
        vehicule.setImmatriculation("123 TUN 4567");
        vehicule.setMarque("Peugeot");
        vehicule.setModele("208");
        vehicule.setTarifJournalier(new BigDecimal("80.00"));
    }

    @Test
    void vehiculeValide_neLevePasDException() {
        assertDoesNotThrow(() -> validator.valider(vehicule));
    }

    @Test
    void vehiculeNul_leveUneException() {
        assertThrows(IllegalArgumentException.class, () -> validator.valider(null));
    }

    @Test
    void tarifNegatifOuNul_leveUneException() {
        vehicule.setTarifJournalier(BigDecimal.ZERO);
        assertThrows(IllegalArgumentException.class, () -> validator.valider(vehicule));
        vehicule.setTarifJournalier(null);
        assertThrows(IllegalArgumentException.class, () -> validator.valider(vehicule));
    }

    @Test
    void immatriculationVide_leveUneException() {
        vehicule.setImmatriculation("  ");
        assertThrows(IllegalArgumentException.class, () -> validator.valider(vehicule));
    }

    @Test
    void marqueVide_leveUneException() {
        vehicule.setMarque("");
        assertThrows(IllegalArgumentException.class, () -> validator.valider(vehicule));
    }

    @Test
    void modeleNul_leveUneException() {
        vehicule.setModele(null);
        assertThrows(IllegalArgumentException.class, () -> validator.valider(vehicule));
    }
}
