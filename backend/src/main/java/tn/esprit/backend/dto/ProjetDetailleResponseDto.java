package tn.esprit.backend.dto;

import java.time.LocalDate;

public record ProjetDetailleResponseDto(
        Long id,
        String description,
        String technologie,
        Double coutProvisoire,
        LocalDate dateDebut,
        ProjetReferenceResponseDto projet
) {
}
