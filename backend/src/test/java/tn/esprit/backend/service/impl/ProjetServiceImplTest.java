package tn.esprit.backend.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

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
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl service;

    private Projet projet;

    @BeforeEach
    void setUp() {
        projet = Projet.builder().id(1L).build();
    }

    @Test
    void add_sauvegarde() {
        when(projetRepository.save(projet)).thenReturn(projet);

        assertSame(projet, service.addProjet(projet));
    }

    @Test
    void update_modifieLesChamps() {
        Projet modifie = Projet.builder().id(1L).sujet("DevOps").build();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet resultat = service.updateProjet(modifie);

        assertEquals(modifie.getSujet(), resultat.getSujet());
    }

    @Test
    void update_lanceExceptionSiIntrouvable() {
        when(projetRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.updateProjet(projet));
        verify(projetRepository, never()).save(projet);
    }

    @Test
    void delete_supprimeParId() {
        service.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getById_retourneLElement() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertSame(projet, service.getProjetById(1L));
    }

    @Test
    void getById_retourneNullSiIntrouvable() {
        when(projetRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(service.getProjetById(1L));
    }

    @Test
    void getAll_retourneLaListe() {
        when(projetRepository.findAll()).thenReturn(List.of(projet));

        assertEquals(List.of(projet), service.getAllProjets());
    }
}
