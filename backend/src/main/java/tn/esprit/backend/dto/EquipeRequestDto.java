package tn.esprit.backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record EquipeRequestDto(
        @NotBlank String nom,
        @NotBlank String specialite,
        @Valid EntrepriseReferenceRequestDto entreprise
) {
}
