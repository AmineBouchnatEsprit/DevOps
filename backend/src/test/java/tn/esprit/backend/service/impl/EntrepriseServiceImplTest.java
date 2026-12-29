package tn.esprit.backend.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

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
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl service;

    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = Entreprise.builder().id(1L).build();
    }

    @Test
    void add_sauvegarde() {
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        assertSame(entreprise, service.addEntreprise(entreprise));
    }

    @Test
    void update_modifieLesChamps() {
        Entreprise modifie = Entreprise.builder().id(1L).nom("Entreprise A").adresse("Tunis").build();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise resultat = service.updateEntreprise(modifie);

        assertEquals(modifie.getNom(), resultat.getNom());
        assertEquals(modifie.getAdresse(), resultat.getAdresse());
    }

    @Test
    void update_lanceExceptionSiIntrouvable() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.updateEntreprise(entreprise));
        verify(entrepriseRepository, never()).save(entreprise);
    }

    @Test
    void delete_supprimeParId() {
        service.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getById_retourneLElement() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        assertSame(entreprise, service.getEntrepriseById(1L));
    }

    @Test
    void getById_retourneNullSiIntrouvable() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(service.getEntrepriseById(1L));
    }

    @Test
    void getAll_retourneLaListe() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise));

        assertEquals(List.of(entreprise), service.getAllEntreprises());
    }
}
