package tn.esprit.backend.service;

import tn.esprit.backend.dto.ProjetDetailleRequestDto;
import tn.esprit.backend.dto.ProjetDetailleResponseDto;
import tn.esprit.backend.dto.ProjetDetailleUpdateDto;

import java.util.List;

public interface IProjetDetailleService {
    ProjetDetailleResponseDto addProjetDetaille(ProjetDetailleRequestDto projetDetaille);
    ProjetDetailleResponseDto updateProjetDetaille(ProjetDetailleUpdateDto projetDetaille);
    void deleteProjetDetaille(Long id);
    ProjetDetailleResponseDto getProjetDetailleById(Long id);
    List<ProjetDetailleResponseDto> getAllProjetsDetailles();
    List<ProjetDetailleResponseDto> getProjetDetaillesByProjet(Long projetId);
    ProjetDetailleResponseDto assignProjetDetailleToProjet(Long projetDetailleId, Long projetId);
}
