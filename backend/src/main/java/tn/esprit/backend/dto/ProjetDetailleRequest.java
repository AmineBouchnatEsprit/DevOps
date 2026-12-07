package tn.esprit.backend.dto;

import java.time.LocalDate;
import tn.esprit.backend.entity.ProjetDetaille;

public record ProjetDetailleRequest(Long id, String description, String technologie, Double coutProvisoire, LocalDate dateDebut) {

    public ProjetDetaille toEntity() {
        return ProjetDetaille.builder().id(id).description(description).technologie(technologie).coutProvisoire(coutProvisoire).dateDebut(dateDebut).build();
    }
}
