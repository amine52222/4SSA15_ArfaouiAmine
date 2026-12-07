package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetRequestDto;
import tn.esprit.backend.dto.ProjetResponseDto;
import tn.esprit.backend.dto.ProjetUpdateDto;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin("*")
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public ProjetResponseDto addProjet(@Valid @RequestBody ProjetRequestDto projet) {
        return projetService.addProjet(projet);
    }

    @PutMapping("/update")
    public ProjetResponseDto updateProjet(@Valid @RequestBody ProjetUpdateDto projet) {
        return projetService.updateProjet(projet);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetResponseDto getProjetById(@PathVariable Long id) {
        return projetService.getProjetById(id);
    }

    @GetMapping("/all")
    public List<ProjetResponseDto> getAllProjets() {
        return projetService.getAllProjets();
    }
}
