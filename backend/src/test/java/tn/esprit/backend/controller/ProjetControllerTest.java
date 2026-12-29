package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService service;

    @InjectMocks
    private ProjetController controller;

    private final Projet projet = Projet.builder().id(1L).build();
    private final ProjetRequest requete = new ProjetRequest(1L, "DevOps");

    @Test
    void add_convertitLaRequeteEtAppelleLeService() {
        when(service.addProjet(any(Projet.class))).thenAnswer(appel -> appel.getArgument(0));

        Projet envoye = controller.addProjet(requete);

        assertEquals(requete.id(), envoye.getId());
        assertEquals(requete.sujet(), envoye.getSujet());
    }

    @Test
    void update_convertitLaRequeteEtAppelleLeService() {
        when(service.updateProjet(any(Projet.class))).thenAnswer(appel -> appel.getArgument(0));

        Projet envoye = controller.updateProjet(requete);

        assertEquals(requete.id(), envoye.getId());
        assertEquals(requete.sujet(), envoye.getSujet());
    }

    @Test
    void delete_appelleLeService() {
        controller.deleteProjet(1L);

        verify(service).deleteProjet(1L);
    }

    @Test
    void getById_retourneLElement() {
        when(service.getProjetById(1L)).thenReturn(projet);

        assertSame(projet, controller.getProjetById(1L));
    }

    @Test
    void getAll_retourneLaListe() {
        when(service.getAllProjets()).thenReturn(List.of(projet));

        assertEquals(List.of(projet), controller.getAllProjets());
    }
}
