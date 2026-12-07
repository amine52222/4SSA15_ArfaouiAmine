package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseReferenceRequestDto;
import tn.esprit.backend.dto.EntrepriseRequestDto;
import tn.esprit.backend.dto.EntrepriseUpdateDto;
import tn.esprit.backend.dto.EquipeRequestDto;
import tn.esprit.backend.dto.EquipeUpdateDto;
import tn.esprit.backend.dto.ProjetDetailleRequestDto;
import tn.esprit.backend.dto.ProjetDetailleUpdateDto;
import tn.esprit.backend.dto.ProjetReferenceRequestDto;
import tn.esprit.backend.dto.ProjetUpdateDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;
import tn.esprit.backend.service.impl.EquipeServiceImpl;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DtoServiceMappingTests {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private ProjetRepository projetRepository;

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Test
    void entrepriseCreateInitializesItsRelationshipCollection() {
        when(entrepriseRepository.save(any(Entreprise.class))).thenAnswer(invocation -> {
            Entreprise entity = invocation.getArgument(0);
            entity.setId(11L);
            return entity;
        });

        var response = new EntrepriseServiceImpl(entrepriseRepository)
                .addEntreprise(new EntrepriseRequestDto("Company", "Address"));

        assertEquals(11L, response.id());
        ArgumentCaptor<Entreprise> savedEntreprise = ArgumentCaptor.forClass(Entreprise.class);
        verify(entrepriseRepository).save(savedEntreprise.capture());
        assertNotNull(savedEntreprise.getValue().getEquipes());
    }

    @Test
    void entrepriseUpdateMutatesTheLoadedEntity() {
        Entreprise existing = new Entreprise();
        existing.setId(1L);
        List<Equipe> equipes = new ArrayList<>();
        existing.setEquipes(equipes);
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(entrepriseRepository.save(existing)).thenReturn(existing);

        var response = new EntrepriseServiceImpl(entrepriseRepository)
                .updateEntreprise(new EntrepriseUpdateDto(1L, "Updated", "New address"));

        assertEquals(1L, response.id());
        assertEquals("Updated", existing.getNom());
        assertEquals("New address", existing.getAdresse());
        assertSame(equipes, existing.getEquipes());
        verify(entrepriseRepository).save(existing);
    }

    @Test
    void equipeUpdateRetainsRelationshipsWhenTheDtoOmitsThem() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(2L);
        entreprise.setNom("Existing");
        Equipe existing = new Equipe();
        existing.setId(3L);
        existing.setEntreprise(entreprise);
        Projet projet = new Projet();
        projet.setId(4L);
        existing.setProjets(new ArrayList<>(List.of(projet)));
        when(equipeRepository.findById(3L)).thenReturn(Optional.of(existing));
        when(equipeRepository.save(existing)).thenReturn(existing);

        var response = new EquipeServiceImpl(equipeRepository, entrepriseRepository, projetRepository)
                .updateEquipe(new EquipeUpdateDto(3L, "Updated", "Engineering", null));

        assertEquals(2L, response.entreprise().id());
        assertSame(entreprise, existing.getEntreprise());
        assertEquals(List.of(projet), existing.getProjets());
        verify(equipeRepository).save(existing);
    }

    @Test
    void projetUpdateRetainsExistingAssociations() {
        Projet existing = new Projet();
        existing.setId(5L);
        Equipe equipe = new Equipe();
        ProjetDetaille detaille = new ProjetDetaille();
        existing.setEquipes(new ArrayList<>(List.of(equipe)));
        existing.setProjetsDetailles(new ArrayList<>(List.of(detaille)));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(projetRepository.save(existing)).thenReturn(existing);

        var response = new ProjetServiceImpl(projetRepository)
                .updateProjet(new ProjetUpdateDto(5L, "New subject"));

        assertEquals("New subject", response.sujet());
        assertEquals(List.of(equipe), existing.getEquipes());
        assertEquals(List.of(detaille), existing.getProjetsDetailles());
        verify(projetRepository).save(existing);
    }

    @Test
    void projetDetailleCreateResolvesProjectReferenceAndReturnsOnlyItsId() {
        Projet projet = new Projet();
        projet.setId(6L);
        ProjetDetaille saved = new ProjetDetaille();
        saved.setId(7L);
        saved.setProjet(projet);
        when(projetRepository.findById(6L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(any(ProjetDetaille.class))).thenReturn(saved);

        var response = new ProjetDetailleServiceImpl(projetDetailleRepository, projetRepository)
                .addProjetDetaille(new ProjetDetailleRequestDto(
                        "Description", "Java", 10.0, LocalDate.of(2026, 1, 1),
                        new ProjetReferenceRequestDto(6L)));

        assertEquals(6L, response.projet().id());
        verify(projetRepository).findById(6L);
    }

    @Test
    void projetDetailleUpdateRetainsProjectWhenTheDtoOmitsIt() {
        Projet projet = new Projet();
        projet.setId(9L);
        ProjetDetaille existing = new ProjetDetaille();
        existing.setId(10L);
        existing.setProjet(projet);
        when(projetDetailleRepository.findById(10L)).thenReturn(Optional.of(existing));
        when(projetDetailleRepository.save(existing)).thenReturn(existing);

        var response = new ProjetDetailleServiceImpl(projetDetailleRepository, projetRepository)
                .updateProjetDetaille(new ProjetDetailleUpdateDto(
                        10L, "Updated description", "Java", 12.0, LocalDate.of(2026, 2, 1), null));

        assertEquals(9L, response.projet().id());
        assertSame(projet, existing.getProjet());
        verify(projetDetailleRepository).save(existing);
    }

    @Test
    void equipeCreateResolvesEntrepriseReference() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(8L);
        when(entrepriseRepository.findById(8L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var response = new EquipeServiceImpl(equipeRepository, entrepriseRepository, projetRepository)
                .addEquipe(new EquipeRequestDto(
                        "Team", "Engineering", new EntrepriseReferenceRequestDto(8L)));

        assertEquals(8L, response.entreprise().id());
        verify(entrepriseRepository).findById(8L);
    }
}
