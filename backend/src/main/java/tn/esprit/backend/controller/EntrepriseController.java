package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import tn.esprit.backend.dto.EntrepriseRequestDto;
import tn.esprit.backend.dto.EntrepriseResponseDto;
import tn.esprit.backend.dto.EntrepriseUpdateDto;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin("*")
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseResponseDto addEntreprise(@Valid @RequestBody EntrepriseRequestDto entreprise) {
        return entrepriseService.addEntreprise(entreprise);
    }

    @PutMapping("/update")
    public EntrepriseResponseDto updateEntreprise(@Valid @RequestBody EntrepriseUpdateDto entreprise) {
        return entrepriseService.updateEntreprise(entreprise);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseResponseDto getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<EntrepriseResponseDto> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }
}
