package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Agence;
import com.example.projetSI.projetSI.domain.Employe;
import com.example.projetSI.projetSI.exception.ResourceNotFoundException;
import com.example.projetSI.projetSI.repository.AgenceRepository;
import com.example.projetSI.projetSI.repository.EmployeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * Tests de l'affectation / desaffectation Employe <-> Agence.
 */
@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private EmployeRepository employeRepository;

    @Mock
    private AgenceRepository agenceRepository;

    @InjectMocks
    private EmployeServiceImpl employeService;

    @Test
    void affecterEmploye_associeLEmployeALAgence() {
        Employe employe = new Employe();
        employe.setIdEmploye(1L);
        Agence agence = new Agence();
        agence.setIdAgence(2L);
        when(employeRepository.findById(1L)).thenReturn(Optional.of(employe));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(agence));
        when(employeRepository.save(any(Employe.class))).thenAnswer(inv -> inv.getArgument(0));

        Employe result = employeService.affecterEmploye(1L, 2L);

        assertSame(agence, result.getAgence());
        verify(employeRepository).save(employe);
    }

    @Test
    void desaffecterEmploye_retireLAgence() {
        Employe employe = new Employe();
        employe.setIdEmploye(1L);
        employe.setAgence(new Agence());
        when(employeRepository.findById(1L)).thenReturn(Optional.of(employe));
        when(employeRepository.save(any(Employe.class))).thenAnswer(inv -> inv.getArgument(0));

        Employe result = employeService.desaffecterEmploye(1L);

        assertNull(result.getAgence());
    }

    @Test
    void affecterEmploye_employeInconnu_leveUneException() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeService.affecterEmploye(99L, 2L));

        verifyNoInteractions(agenceRepository);
    }

    @Test
    void affecterEmploye_agenceInconnue_neSauvegardeRien() {
        when(employeRepository.findById(1L)).thenReturn(Optional.of(new Employe()));
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeService.affecterEmploye(1L, 99L));

        verify(employeRepository, never()).save(any(Employe.class));
    }

    @Test
    void retrieveEmploye_inconnu_leveUneException() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeService.retrieveEmploye(99L));
    }
}
