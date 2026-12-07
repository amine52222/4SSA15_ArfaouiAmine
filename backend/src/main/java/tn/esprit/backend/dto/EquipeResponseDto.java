package tn.esprit.backend.dto;

public record EquipeResponseDto(
        Long id,
        String nom,
        String specialite,
        EntrepriseReferenceResponseDto entreprise
) {
}
