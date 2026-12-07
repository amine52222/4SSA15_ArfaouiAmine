package tn.esprit.backend.service;

import tn.esprit.backend.dto.EquipeRequestDto;
import tn.esprit.backend.dto.EquipeResponseDto;
import tn.esprit.backend.dto.EquipeUpdateDto;

import java.util.List;

public interface IEquipeService {
    EquipeResponseDto addEquipe(EquipeRequestDto equipe);
    EquipeResponseDto updateEquipe(EquipeUpdateDto equipe);
    void deleteEquipe(Long id);
    EquipeResponseDto getEquipeById(Long id);
    List<EquipeResponseDto> getAllEquipes();
    List<EquipeResponseDto> getEquipesByEntreprise(Long entrepriseId);
    EquipeResponseDto assignEquipeToEntreprise(Long equipeId, Long entrepriseId);
    EquipeResponseDto assignEquipeToProjet(Long equipeId, Long projetId);
}
