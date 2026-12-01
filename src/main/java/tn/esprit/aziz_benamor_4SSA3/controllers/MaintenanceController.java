package tn.esprit.aziz_benamor_4SSA3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aziz_benamor_4SSA3.entities.Maintenance;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IMaintenanceService;

import java.util.List;
import java.time.LocalDate;

@AllArgsConstructor
@RestController
@RequestMapping("/Maintenance")
public class MaintenanceController {
    IMaintenanceService maintenanceService;

    @PostMapping("/ajouter")
    public Maintenance ajouterMaintenance(@RequestBody Maintenance m) {
        return maintenanceService.ajouterMaintenance(m);
    }

    @PutMapping("/modifier")
    public Maintenance updateMaintenance(@RequestBody Maintenance m) {
        return maintenanceService.updateMaintenance(m);
    }

    @DeleteMapping("/suprimer/{id}")
    public void deleteMaintenance(@PathVariable Long id) {
        maintenanceService.deleteMaintenance(id);
    }

    @GetMapping("/get/{id}")
    public Maintenance getMaintenance(@PathVariable Long id) {
        return maintenanceService.getMaintenance(id);
    }

    @GetMapping("/getAll")
    public List<Maintenance> getMaintenances() {
        return maintenanceService.getMaintenances();
    }

    @GetMapping("/recherche/fin-entre")
    public List<Maintenance> rechercherFinEntre(@RequestParam LocalDate dateDebut, @RequestParam LocalDate dateFin) {
        return maintenanceService.rechercherFinEntre(dateDebut, dateFin);
    }
}
