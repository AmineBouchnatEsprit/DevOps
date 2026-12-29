package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService service;

    @InjectMocks
    private EntrepriseController controller;

    private final Entreprise entreprise = Entreprise.builder().id(1L).build();
    private final EntrepriseRequest requete = new EntrepriseRequest(1L, "Entreprise A", "Tunis");

    @Test
    void add_convertitLaRequeteEtAppelleLeService() {
        when(service.addEntreprise(any(Entreprise.class))).thenAnswer(appel -> appel.getArgument(0));

        Entreprise envoye = controller.addEntreprise(requete);

        assertEquals(requete.id(), envoye.getId());
        assertEquals(requete.nom(), envoye.getNom());
        assertEquals(requete.adresse(), envoye.getAdresse());
    }

    @Test
    void update_convertitLaRequeteEtAppelleLeService() {
        when(service.updateEntreprise(any(Entreprise.class))).thenAnswer(appel -> appel.getArgument(0));

        Entreprise envoye = controller.updateEntreprise(requete);

        assertEquals(requete.id(), envoye.getId());
        assertEquals(requete.nom(), envoye.getNom());
        assertEquals(requete.adresse(), envoye.getAdresse());
    }

    @Test
    void delete_appelleLeService() {
        controller.deleteEntreprise(1L);

        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getById_retourneLElement() {
        when(service.getEntrepriseById(1L)).thenReturn(entreprise);

        assertSame(entreprise, controller.getEntrepriseById(1L));
    }

    @Test
    void getAll_retourneLaListe() {
        when(service.getAllEntreprises()).thenReturn(List.of(entreprise));

        assertEquals(List.of(entreprise), controller.getAllEntreprises());
    }
}
