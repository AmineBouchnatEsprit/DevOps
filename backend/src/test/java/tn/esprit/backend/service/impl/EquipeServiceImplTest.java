package tn.esprit.backend.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl service;

    private Equipe equipe;

    @BeforeEach
    void setUp() {
        equipe = Equipe.builder().id(1L).build();
    }

    @Test
    void add_sauvegarde() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.addEquipe(equipe));
    }

    @Test
    void update_modifieLesChamps() {
        Equipe modifie = Equipe.builder().id(1L).nom("Equipe A").specialite("Java").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = service.updateEquipe(modifie);

        assertEquals(modifie.getNom(), resultat.getNom());
        assertEquals(modifie.getSpecialite(), resultat.getSpecialite());
    }

    @Test
    void update_lanceExceptionSiIntrouvable() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.updateEquipe(equipe));
        verify(equipeRepository, never()).save(equipe);
    }

    @Test
    void delete_supprimeParId() {
        service.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getById_retourneLElement() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        assertSame(equipe, service.getEquipeById(1L));
    }

    @Test
    void getById_retourneNullSiIntrouvable() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(service.getEquipeById(1L));
    }

    @Test
    void getAll_retourneLaListe() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), service.getAllEquipes());
    }

    @Test
    void getEquipesByEntreprise_retourneLaListeFiltree() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), service.getEquipesByEntreprise(5L));
    }

    @Test
    void assignEquipeToEntreprise_associeEtSauvegarde() {
        Entreprise entreprise = Entreprise.builder().id(5L).build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        service.assignEquipeToEntreprise(1L, 5L);

        assertSame(entreprise, equipe.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToEntreprise_lanceExceptionSiEquipeIntrouvable() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignEquipeToEntreprise_lanceExceptionSiEntrepriseIntrouvable() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.assignEquipeToEntreprise(1L, 5L));
        verify(equipeRepository, never()).save(equipe);
    }

    @Test
    void assignEquipeToProjet_associeEtSauvegarde() {
        Projet projet = Projet.builder().id(5L).build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        service.assignEquipeToProjet(1L, 5L);

        assertTrue(equipe.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_lanceExceptionSiEquipeIntrouvable() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.assignEquipeToProjet(1L, 5L));
    }

    @Test
    void assignEquipeToProjet_lanceExceptionSiProjetIntrouvable() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.assignEquipeToProjet(1L, 5L));
        verify(equipeRepository, never()).save(equipe);
    }
}
