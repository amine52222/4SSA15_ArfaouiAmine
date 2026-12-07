package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EntrepriseReferenceResponseDto;
import tn.esprit.backend.dto.EquipeRequestDto;
import tn.esprit.backend.dto.EquipeResponseDto;
import tn.esprit.backend.dto.EquipeUpdateDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class EquipeServiceImpl implements IEquipeService {

    EquipeRepository equipeRepository;
    EntrepriseRepository entrepriseRepository;
    ProjetRepository projetRepository;

    @Override
    public EquipeResponseDto addEquipe(EquipeRequestDto equipe) {
        Equipe entity = new Equipe();
        entity.setNom(equipe.nom());
        entity.setSpecialite(equipe.specialite());
        if (equipe.entreprise() != null) {
            entity.setEntreprise(findEntreprise(equipe.entreprise().id()));
        }
        return toResponse(equipeRepository.save(entity));
    }

    @Override
    public EquipeResponseDto updateEquipe(EquipeUpdateDto equipe) {
        Equipe existing = findEquipe(equipe.id());
        existing.setNom(equipe.nom());
        existing.setSpecialite(equipe.specialite());
        if (equipe.entreprise() != null) {
            existing.setEntreprise(findEntreprise(equipe.entreprise().id()));
        }
        return toResponse(equipeRepository.save(existing));
    }

    @Override
    public void deleteEquipe(Long id) {
        equipeRepository.delete(findEquipe(id));
    }

    @Override
    public EquipeResponseDto getEquipeById(Long id) {
        return toResponse(findEquipe(id));
    }

    @Override
    public List<EquipeResponseDto> getAllEquipes() {
        return equipeRepository.findAll().stream()
                .map(EquipeServiceImpl::toResponse)
                .toList();
    }

    @Override
    public List<EquipeResponseDto> getEquipesByEntreprise(Long entrepriseId) {
        return equipeRepository.findByEntrepriseId(entrepriseId).stream()
                .map(EquipeServiceImpl::toResponse)
                .toList();
    }

    @Override
    public EquipeResponseDto assignEquipeToEntreprise(Long equipeId, Long entrepriseId) {
        Equipe equipe = findEquipe(equipeId);
        Entreprise entreprise = findEntreprise(entrepriseId);
        equipe.setEntreprise(entreprise);
        return toResponse(equipeRepository.save(equipe));
    }

    @Override
    public EquipeResponseDto assignEquipeToProjet(Long equipeId, Long projetId) {
        Equipe equipe = findEquipe(equipeId);
        Projet projet = findProjet(projetId);
        if (!equipe.getProjets().contains(projet)) {
            equipe.getProjets().add(projet);
        }
        return toResponse(equipeRepository.save(equipe));
    }

    private Equipe findEquipe(Long id) {
        return equipeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipe not found: " + id));
    }

    private Entreprise findEntreprise(Long id) {
        return entrepriseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Entreprise not found: " + id));
    }

    private Projet findProjet(Long id) {
        return projetRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Projet not found: " + id));
    }

    private static EquipeResponseDto toResponse(Equipe equipe) {
        EntrepriseReferenceResponseDto entreprise = equipe.getEntreprise() == null
                ? null
                : new EntrepriseReferenceResponseDto(
                        equipe.getEntreprise().getId(),
                        equipe.getEntreprise().getNom());
        return new EquipeResponseDto(
                equipe.getId(),
                equipe.getNom(),
                equipe.getSpecialite(),
                entreprise);
    }
}
