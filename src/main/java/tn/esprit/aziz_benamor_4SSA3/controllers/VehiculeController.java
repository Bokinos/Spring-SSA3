package tn.esprit.aziz_benamor_4SSA3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aziz_benamor_4SSA3.entities.Vehicule;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IVehiculeService;

import java.util.Set;

@AllArgsConstructor
@RestController
@RequestMapping("/Vehicule")
public class VehiculeController {
    IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule v) {
        return vehiculeService.ajouterVehicule(v);
    }

    @PutMapping("/modifier")
    public Vehicule updateVehicule(@RequestBody Vehicule v) {
        return vehiculeService.updateVehicule(v);
    }

    @DeleteMapping("/suprimer/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @GetMapping("/get/{id}")
    public Vehicule getVehicule(@PathVariable Long id) {
        return vehiculeService.getVehicule(id);
    }

    @GetMapping("/getAll")
    public Set<Vehicule> getVehicules() {
        return vehiculeService.getVehicules();
    }
}
