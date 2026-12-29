package tn.esprit.backend.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.repository.ProjetDetailleRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl service;

    private ProjetDetaille projetDetaille;

    @BeforeEach
    void setUp() {
        projetDetaille = ProjetDetaille.builder().id(1L).build();
    }

    @Test
    void add_sauvegarde() {
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        assertSame(projetDetaille, service.addProjetDetaille(projetDetaille));
    }

    @Test
    void update_modifieLesChamps() {
        ProjetDetaille modifie = ProjetDetaille.builder().id(1L).description("API").technologie("Spring").coutProvisoire(1500.0).dateDebut(LocalDate.of(2026, 1, 15)).build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        ProjetDetaille resultat = service.updateProjetDetaille(modifie);

        assertEquals(modifie.getDescription(), resultat.getDescription());
        assertEquals(modifie.getTechnologie(), resultat.getTechnologie());
        assertEquals(modifie.getCoutProvisoire(), resultat.getCoutProvisoire());
        assertEquals(modifie.getDateDebut(), resultat.getDateDebut());
    }

    @Test
    void update_lanceExceptionSiIntrouvable() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.updateProjetDetaille(projetDetaille));
        verify(projetDetailleRepository, never()).save(projetDetaille);
    }

    @Test
    void delete_supprimeParId() {
        service.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getById_retourneLElement() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));

        assertSame(projetDetaille, service.getProjetDetailleById(1L));
    }

    @Test
    void getById_retourneNullSiIntrouvable() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(service.getProjetDetailleById(1L));
    }

    @Test
    void getAll_retourneLaListe() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(projetDetaille));

        assertEquals(List.of(projetDetaille), service.getAllProjetsDetailles());
    }

    @Test
    void getProjetDetaillesByProjet_retourneLaListeFiltree() {
        when(projetDetailleRepository.findByProjetId(5L)).thenReturn(List.of(projetDetaille));

        assertEquals(List.of(projetDetaille), service.getProjetDetaillesByProjet(5L));
    }

    @Test
    void assignProjetDetailleToProjet_associeEtSauvegarde() {
        Projet projet = Projet.builder().id(5L).build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        service.assignProjetDetailleToProjet(1L, 5L);

        assertSame(projet, projetDetaille.getProjet());
        verify(projetDetailleRepository).save(projetDetaille);
    }

    @Test
    void assignProjetDetailleToProjet_lanceExceptionSiProjetDetailleIntrouvable() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.assignProjetDetailleToProjet(1L, 5L));
    }

    @Test
    void assignProjetDetailleToProjet_lanceExceptionSiProjetIntrouvable() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(projetRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.assignProjetDetailleToProjet(1L, 5L));
        verify(projetDetailleRepository, never()).save(projetDetaille);
    }
}
