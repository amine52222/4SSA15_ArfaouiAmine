package tn.esprit.backend.service;

import tn.esprit.backend.dto.EntrepriseRequestDto;
import tn.esprit.backend.dto.EntrepriseResponseDto;
import tn.esprit.backend.dto.EntrepriseUpdateDto;

import java.util.List;

public interface IEntrepriseService {
    EntrepriseResponseDto addEntreprise(EntrepriseRequestDto entreprise);
    EntrepriseResponseDto updateEntreprise(EntrepriseUpdateDto entreprise);
    void deleteEntreprise(Long id);
    EntrepriseResponseDto getEntrepriseById(Long id);
    List<EntrepriseResponseDto> getAllEntreprises();
}
