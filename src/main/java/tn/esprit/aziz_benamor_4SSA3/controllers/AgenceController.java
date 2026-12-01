package tn.esprit.aziz_benamor_4SSA3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aziz_benamor_4SSA3.entities.Agence;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IAgenceService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/Agence")
public class AgenceController {
    IAgenceService agenceService;
    @PostMapping("/ajouter")
    public Agence ajouterAgence(@RequestBody Agence a) {
        return agenceService.ajouterAgence(a);
    }
    @PutMapping("/modifier")
    public Agence updateAgence(@RequestBody Agence a) {
        return agenceService.updateAgence(a);
    }
    @DeleteMapping("/suprimer/{id}")
    public void deleteAgence(@PathVariable Long id) {
        agenceService.deleteAgence(id);
    }
    @GetMapping("/get/{id}")
    public  Agence getAgence(@PathVariable Long id) {
        return agenceService.getAgence(id);
    }
    @GetMapping("/getAll")
    public List<Agence> getAgences() {
        return agenceService.getAgences();
    }

    @GetMapping("/recherche/ville")
    public List<Agence> rechercherParVille(@RequestParam String valeur) { return agenceService.rechercherParVille(valeur); }

    @GetMapping("/recherche/nom-termine-par")
    public List<Agence> rechercherNomSeTerminantPar(@RequestParam String valeur) { return agenceService.rechercherNomSeTerminantPar(valeur); }

}
