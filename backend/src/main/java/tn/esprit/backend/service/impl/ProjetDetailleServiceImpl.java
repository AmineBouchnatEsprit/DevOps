package tn.esprit.backend.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetDetailleServiceImpl implements IProjetDetailleService {

    private final ProjetDetailleRepository projetDetailleRepository;
    private final ProjetRepository projetRepository;

    @Override
    public ProjetDetaille addProjetDetaille(ProjetDetaille projetDetaille) {
        return projetDetailleRepository.save(projetDetaille);
    }

    @Override
    public ProjetDetaille updateProjetDetaille(ProjetDetaille projetDetaille) {
        ProjetDetaille existant = projetDetailleRepository.findById(projetDetaille.getId())
                .orElseThrow(() -> new EntityNotFoundException("ProjetDetaille introuvable : " + projetDetaille.getId()));
        existant.setDescription(projetDetaille.getDescription());
        existant.setTechnologie(projetDetaille.getTechnologie());
        existant.setCoutProvisoire(projetDetaille.getCoutProvisoire());
        existant.setDateDebut(projetDetaille.getDateDebut());
        return projetDetailleRepository.save(existant);
    }

    @Override
    public void deleteProjetDetaille(Long id) {
        projetDetailleRepository.deleteById(id);
    }

    @Override
    public ProjetDetaille getProjetDetailleById(Long id) {
        return projetDetailleRepository.findById(id).orElse(null);
    }

    @Override
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleRepository.findAll();
    }

    @Override
    public List<ProjetDetaille> getProjetDetaillesByProjet(Long projetId) {
        return projetDetailleRepository.findByProjetId(projetId);
    }

    @Override
    public ProjetDetaille assignProjetDetailleToProjet(Long projetDetailleId, Long projetId) {
        ProjetDetaille projetDetaille = projetDetailleRepository.findById(projetDetailleId)
                .orElseThrow(() -> new EntityNotFoundException("Projet détaillé introuvable : " + projetDetailleId));
        Projet projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new EntityNotFoundException("Projet introuvable : " + projetId));
        projetDetaille.setProjet(projet);
        return projetDetailleRepository.save(projetDetaille);
    }
}
