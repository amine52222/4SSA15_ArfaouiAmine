package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetRequestDto;
import tn.esprit.backend.dto.ProjetResponseDto;
import tn.esprit.backend.dto.ProjetUpdateDto;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class ProjetServiceImpl implements IProjetService {

    ProjetRepository projetRepository;

    @Override
    public ProjetResponseDto addProjet(ProjetRequestDto projet) {
        Projet entity = new Projet();
        entity.setSujet(projet.sujet());
        return toResponse(projetRepository.save(entity));
    }

    @Override
    public ProjetResponseDto updateProjet(ProjetUpdateDto projet) {
        Projet existing = findProjet(projet.id());
        existing.setSujet(projet.sujet());
        return toResponse(projetRepository.save(existing));
    }

    @Override
    public void deleteProjet(Long id) {
        projetRepository.delete(findProjet(id));
    }

    @Override
    public ProjetResponseDto getProjetById(Long id) {
        return toResponse(findProjet(id));
    }

    @Override
    public List<ProjetResponseDto> getAllProjets() {
        return projetRepository.findAll().stream()
                .map(ProjetServiceImpl::toResponse)
                .toList();
    }

    private Projet findProjet(Long id) {
        return projetRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Projet not found: " + id));
    }

    private static ProjetResponseDto toResponse(Projet projet) {
        return new ProjetResponseDto(projet.getId(), projet.getSujet());
    }
}
