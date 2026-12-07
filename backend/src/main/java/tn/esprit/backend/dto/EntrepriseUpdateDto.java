package tn.esprit.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EntrepriseUpdateDto(
        @NotNull @Positive Long id,
        @NotBlank String nom,
        @NotBlank String adresse
) {
}
