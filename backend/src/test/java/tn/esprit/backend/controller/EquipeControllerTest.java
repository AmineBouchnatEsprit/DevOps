package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService service;

    @InjectMocks
    private EquipeController controller;

    private final Equipe equipe = Equipe.builder().id(1L).build();
    private final EquipeRequest requete = new EquipeRequest(1L, "Equipe A", "Java");

    @Test
    void add_convertitLaRequeteEtAppelleLeService() {
        when(service.addEquipe(any(Equipe.class))).thenAnswer(appel -> appel.getArgument(0));

        Equipe envoye = controller.addEquipe(requete);

        assertEquals(requete.id(), envoye.getId());
        assertEquals(requete.nom(), envoye.getNom());
        assertEquals(requete.specialite(), envoye.getSpecialite());
    }

    @Test
    void update_convertitLaRequeteEtAppelleLeService() {
        when(service.updateEquipe(any(Equipe.class))).thenAnswer(appel -> appel.getArgument(0));

        Equipe envoye = controller.updateEquipe(requete);

        assertEquals(requete.id(), envoye.getId());
        assertEquals(requete.nom(), envoye.getNom());
        assertEquals(requete.specialite(), envoye.getSpecialite());
    }

    @Test
    void delete_appelleLeService() {
        controller.deleteEquipe(1L);

        verify(service).deleteEquipe(1L);
    }

    @Test
    void getById_retourneLElement() {
        when(service.getEquipeById(1L)).thenReturn(equipe);

        assertSame(equipe, controller.getEquipeById(1L));
    }

    @Test
    void getAll_retourneLaListe() {
        when(service.getAllEquipes()).thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), controller.getAllEquipes());
    }

    @Test
    void getEquipesByEntreprise_retourneLaListe() {
        when(service.getEquipesByEntreprise(5L)).thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), controller.getEquipesByEntreprise(5L));
    }

    @Test
    void assignEquipeToEntreprise_appelleLeService() {
        when(service.assignEquipeToEntreprise(1L, 5L)).thenReturn(equipe);

        assertSame(equipe, controller.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignEquipeToProjet_appelleLeService() {
        when(service.assignEquipeToProjet(1L, 5L)).thenReturn(equipe);

        assertSame(equipe, controller.assignEquipeToProjet(1L, 5L));
    }
}
