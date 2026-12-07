package tn.esprit.backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public record ProjetDetailleRequestDto(
        @NotBlank String description,
        @NotBlank String technologie,
        @NotNull @PositiveOrZero Double coutProvisoire,
        @NotNull LocalDate dateDebut,
        @Valid ProjetReferenceRequestDto projet
) {
}
