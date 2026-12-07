package tn.esprit.backend.service;

import tn.esprit.backend.dto.ProjetRequestDto;
import tn.esprit.backend.dto.ProjetResponseDto;
import tn.esprit.backend.dto.ProjetUpdateDto;

import java.util.List;

public interface IProjetService {
    ProjetResponseDto addProjet(ProjetRequestDto projet);
    ProjetResponseDto updateProjet(ProjetUpdateDto projet);
    void deleteProjet(Long id);
    ProjetResponseDto getProjetById(Long id);
    List<ProjetResponseDto> getAllProjets();
}
