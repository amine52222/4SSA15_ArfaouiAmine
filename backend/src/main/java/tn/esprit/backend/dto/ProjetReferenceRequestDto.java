package tn.esprit.backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProjetReferenceRequestDto(
        @NotNull @Positive Long id
) {
}
