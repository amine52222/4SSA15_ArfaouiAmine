package tn.esprit.backend.dto;

import jakarta.validation.constraints.NotBlank;

public record ProjetRequestDto(
        @NotBlank String sujet
) {
}
