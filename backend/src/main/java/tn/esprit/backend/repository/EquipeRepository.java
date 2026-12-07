package tn.esprit.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import tn.esprit.backend.entity.Equipe;

import java.util.List;
import java.util.Optional;

public interface EquipeRepository extends JpaRepository<Equipe, Long> {
    @Override
    @EntityGraph(attributePaths = "entreprise")
    Optional<Equipe> findById(Long id);

    @Override
    @EntityGraph(attributePaths = "entreprise")
    List<Equipe> findAll();

    @EntityGraph(attributePaths = "entreprise")
    List<Equipe> findByEntrepriseId(Long entrepriseId);
}
