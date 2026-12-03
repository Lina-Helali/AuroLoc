package com.example.projetSI.projetSI.service.factory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test du patron Factory : le type demande determine le produit retourne.
 */
class FactureFactoryTest {

    private FactureFactory factory;

    @BeforeEach
    void setUp() {
        factory = new FactureFactory(Map.of(
                "facturePdf", new FacturePdf(),
                "factureExcel", new FactureExcel()));
    }

    @Test
    void creerFacture_pdf() {
        Facture facture = factory.creerFacture(TypeFacture.PDF);
        assertInstanceOf(FacturePdf.class, facture);
        assertEquals("PDF", facture.getType());
    }

    @Test
    void creerFacture_excel() {
        Facture facture = factory.creerFacture(TypeFacture.EXCEL);
        assertInstanceOf(FactureExcel.class, facture);
        assertEquals("EXCEL", facture.getType());
    }

    @Test
    void generer_mentionneLeContrat() {
        String resultat = factory.creerFacture(TypeFacture.PDF).generer(42L, 250.0);
        assertTrue(resultat.contains("#42"));
    }

    @Test
    void creerFacture_typeNul_leveUneException() {
        assertThrows(IllegalArgumentException.class, () -> factory.creerFacture(null));
    }
}
