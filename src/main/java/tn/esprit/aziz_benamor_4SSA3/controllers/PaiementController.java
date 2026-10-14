package tn.esprit.aziz_benamor_4SSA3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aziz_benamor_4SSA3.entities.Paiement;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IPaiementService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/Paiement")
public class PaiementController {
    IPaiementService paiementService;

    @PostMapping("/ajouter")
    public Paiement ajouterPaiement(@RequestBody Paiement p) {
        return paiementService.ajouterPaiement(p);
    }

    @PutMapping("/modifier")
    public Paiement updatePaiement(@RequestBody Paiement p) {
        return paiementService.updatePaiement(p);
    }

    @DeleteMapping("/suprimer/{id}")
    public void deletePaiement(@PathVariable Long id) {
        paiementService.deletePaiement(id);
    }

    @GetMapping("/get/{id}")
    public Paiement getPaiement(@PathVariable Long id) {
        return paiementService.getPaiement(id);
    }

    @GetMapping("/getAll")
    public List<Paiement> getPaiements() {
        return paiementService.getPaiements();
    }
}
