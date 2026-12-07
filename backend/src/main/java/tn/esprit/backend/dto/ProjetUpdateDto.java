package tn.esprit.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProjetUpdateDto(
        @NotNull @Positive Long id,
        @NotBlank String sujet
) {
}
