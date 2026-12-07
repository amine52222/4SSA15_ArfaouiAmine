package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EntrepriseRequestDto;
import tn.esprit.backend.dto.EntrepriseResponseDto;
import tn.esprit.backend.dto.EntrepriseUpdateDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class EntrepriseServiceImpl implements IEntrepriseService {

    EntrepriseRepository entrepriseRepository;

    @Override
    public EntrepriseResponseDto addEntreprise(EntrepriseRequestDto entreprise) {
        Entreprise entity = new Entreprise();
        entity.setNom(entreprise.nom());
        entity.setAdresse(entreprise.adresse());
        Entreprise saved = entrepriseRepository.save(entity);
        return toResponse(saved);
    }

    @Override
    public EntrepriseResponseDto updateEntreprise(EntrepriseUpdateDto entreprise) {
        Entreprise existing = findEntreprise(entreprise.id());
        existing.setNom(entreprise.nom());
        existing.setAdresse(entreprise.adresse());
        return toResponse(entrepriseRepository.save(existing));
    }

    @Override
    public void deleteEntreprise(Long id) {
        entrepriseRepository.delete(findEntreprise(id));
    }

    @Override
    public EntrepriseResponseDto getEntrepriseById(Long id) {
        return toResponse(findEntreprise(id));
    }

    @Override
    public List<EntrepriseResponseDto> getAllEntreprises() {
        return entrepriseRepository.findAll().stream()
                .map(EntrepriseServiceImpl::toResponse)
                .toList();
    }

    private Entreprise findEntreprise(Long id) {
        return entrepriseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Entreprise not found: " + id));
    }

    private static EntrepriseResponseDto toResponse(Entreprise entreprise) {
        return new EntrepriseResponseDto(entreprise.getId(), entreprise.getNom(), entreprise.getAdresse());
    }
}
