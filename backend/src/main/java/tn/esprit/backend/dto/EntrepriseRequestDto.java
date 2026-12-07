package tn.esprit.backend.dto;

import jakarta.validation.constraints.NotBlank;

public record EntrepriseRequestDto(
        @NotBlank String nom,
        @NotBlank String adresse
) {
}
