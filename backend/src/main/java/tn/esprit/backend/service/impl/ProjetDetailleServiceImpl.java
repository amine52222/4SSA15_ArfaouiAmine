package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetDetailleRequestDto;
import tn.esprit.backend.dto.ProjetDetailleResponseDto;
import tn.esprit.backend.dto.ProjetDetailleUpdateDto;
import tn.esprit.backend.dto.ProjetReferenceResponseDto;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class ProjetDetailleServiceImpl implements IProjetDetailleService {

    ProjetDetailleRepository projetDetailleRepository;
    ProjetRepository projetRepository;

    @Override
    public ProjetDetailleResponseDto addProjetDetaille(ProjetDetailleRequestDto projetDetaille) {
        ProjetDetaille entity = new ProjetDetaille();
        entity.setDescription(projetDetaille.description());
        entity.setTechnologie(projetDetaille.technologie());
        entity.setCoutProvisoire(projetDetaille.coutProvisoire());
        entity.setDateDebut(projetDetaille.dateDebut());
        if (projetDetaille.projet() != null) {
            entity.setProjet(findProjet(projetDetaille.projet().id()));
        }
        return toResponse(projetDetailleRepository.save(entity));
    }

    @Override
    public ProjetDetailleResponseDto updateProjetDetaille(ProjetDetailleUpdateDto projetDetaille) {
        ProjetDetaille existing = findProjetDetaille(projetDetaille.id());
        existing.setDescription(projetDetaille.description());
        existing.setTechnologie(projetDetaille.technologie());
        existing.setCoutProvisoire(projetDetaille.coutProvisoire());
        existing.setDateDebut(projetDetaille.dateDebut());
        if (projetDetaille.projet() != null) {
            existing.setProjet(findProjet(projetDetaille.projet().id()));
        }
        return toResponse(projetDetailleRepository.save(existing));
    }

    @Override
    public void deleteProjetDetaille(Long id) {
        projetDetailleRepository.delete(findProjetDetaille(id));
    }

    @Override
    public ProjetDetailleResponseDto getProjetDetailleById(Long id) {
        return toResponse(findProjetDetaille(id));
    }

    @Override
    public List<ProjetDetailleResponseDto> getAllProjetsDetailles() {
        return projetDetailleRepository.findAll().stream()
                .map(ProjetDetailleServiceImpl::toResponse)
                .toList();
    }

    @Override
    public List<ProjetDetailleResponseDto> getProjetDetaillesByProjet(Long projetId) {
        return projetDetailleRepository.findByProjetId(projetId).stream()
                .map(ProjetDetailleServiceImpl::toResponse)
                .toList();
    }

    @Override
    public ProjetDetailleResponseDto assignProjetDetailleToProjet(Long projetDetailleId, Long projetId) {
        ProjetDetaille projetDetaille = findProjetDetaille(projetDetailleId);
        Projet projet = findProjet(projetId);
        projetDetaille.setProjet(projet);
        return toResponse(projetDetailleRepository.save(projetDetaille));
    }

    private ProjetDetaille findProjetDetaille(Long id) {
        return projetDetailleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Projet detaille not found: " + id));
    }

    private Projet findProjet(Long id) {
        return projetRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Projet not found: " + id));
    }

    private static ProjetDetailleResponseDto toResponse(ProjetDetaille projetDetaille) {
        ProjetReferenceResponseDto projet = projetDetaille.getProjet() == null
                ? null
                : new ProjetReferenceResponseDto(projetDetaille.getProjet().getId());
        return new ProjetDetailleResponseDto(
                projetDetaille.getId(),
                projetDetaille.getDescription(),
                projetDetaille.getTechnologie(),
                projetDetaille.getCoutProvisoire(),
                projetDetaille.getDateDebut(),
                projet);
    }
}
