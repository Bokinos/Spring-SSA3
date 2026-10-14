package tn.esprit.aziz_benamor_4SSA3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aziz_benamor_4SSA3.entities.Equipement;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IEquipementService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/Equipement")
public class EquipementController {
    IEquipementService equipementService;

    @PostMapping("/ajouter")
    public Equipement ajouterEquipement(@RequestBody Equipement e) {
        return equipementService.ajouterEquipement(e);
    }

    @PutMapping("/modifier")
    public Equipement updateEquipement(@RequestBody Equipement e) {
        return equipementService.updateEquipement(e);
    }

    @DeleteMapping("/suprimer/{id}")
    public void deleteEquipement(@PathVariable Long id) {
        equipementService.deleteEquipement(id);
    }

    @GetMapping("/get/{id}")
    public Equipement getEquipement(@PathVariable Long id) {
        return equipementService.getEquipement(id);
    }

    @GetMapping("/getAll")
    public List<Equipement> getEquipements() {
        return equipementService.getEquipements();
    }
}
