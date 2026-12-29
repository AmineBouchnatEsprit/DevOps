package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService service;

    @InjectMocks
    private ProjetDetailleController controller;

    private final ProjetDetaille projetDetaille = ProjetDetaille.builder().id(1L).build();
    private final ProjetDetailleRequest requete = new ProjetDetailleRequest(1L, "API", "Spring", 1500.0, LocalDate.of(2026, 1, 15));

    @Test
    void add_convertitLaRequeteEtAppelleLeService() {
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenAnswer(appel -> appel.getArgument(0));

        ProjetDetaille envoye = controller.addProjetDetaille(requete);

        assertEquals(requete.id(), envoye.getId());
        assertEquals(requete.description(), envoye.getDescription());
        assertEquals(requete.technologie(), envoye.getTechnologie());
        assertEquals(requete.coutProvisoire(), envoye.getCoutProvisoire());
        assertEquals(requete.dateDebut(), envoye.getDateDebut());
    }

    @Test
    void update_convertitLaRequeteEtAppelleLeService() {
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenAnswer(appel -> appel.getArgument(0));

        ProjetDetaille envoye = controller.updateProjetDetaille(requete);

        assertEquals(requete.id(), envoye.getId());
        assertEquals(requete.description(), envoye.getDescription());
        assertEquals(requete.technologie(), envoye.getTechnologie());
        assertEquals(requete.coutProvisoire(), envoye.getCoutProvisoire());
        assertEquals(requete.dateDebut(), envoye.getDateDebut());
    }

    @Test
    void delete_appelleLeService() {
        controller.deleteProjetDetaille(1L);

        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getById_retourneLElement() {
        when(service.getProjetDetailleById(1L)).thenReturn(projetDetaille);

        assertSame(projetDetaille, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAll_retourneLaListe() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(projetDetaille));

        assertEquals(List.of(projetDetaille), controller.getAllProjetsDetailles());
    }

    @Test
    void getProjetDetaillesByProjet_retourneLaListe() {
        when(service.getProjetDetaillesByProjet(5L)).thenReturn(List.of(projetDetaille));

        assertEquals(List.of(projetDetaille), controller.getProjetDetaillesByProjet(5L));
    }

    @Test
    void assignProjetDetailleToProjet_appelleLeService() {
        when(service.assignProjetDetailleToProjet(1L, 5L)).thenReturn(projetDetaille);

        assertSame(projetDetaille, controller.assignProjetDetailleToProjet(1L, 5L));
    }
}
