package tn.esprit.backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EntrepriseReferenceRequestDto(
        @NotNull @Positive Long id
) {
}
