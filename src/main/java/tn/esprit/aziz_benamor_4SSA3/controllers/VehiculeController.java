package tn.esprit.aziz_benamor_4SSA3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aziz_benamor_4SSA3.entities.Vehicule;
import tn.esprit.aziz_benamor_4SSA3.entities.CategorieVehicule;
import tn.esprit.aziz_benamor_4SSA3.entities.StatutVehicule;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;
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

    @PutMapping("/affecterAgence/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/recherche/marque")
    public List<Vehicule> rechercherParMarque(@RequestParam String valeur) { return vehiculeService.rechercherParMarque(valeur); }

    @GetMapping("/recherche/categorie")
    public List<Vehicule> rechercherParCategorie(@RequestParam CategorieVehicule valeur) { return vehiculeService.rechercherParCategorie(valeur); }

    @GetMapping("/recherche/statut")
    public List<Vehicule> rechercherParStatut(@RequestParam StatutVehicule valeur) { return vehiculeService.rechercherParStatut(valeur); }

    @GetMapping("/recherche/marque-contient")
    public List<Vehicule> rechercherMarqueContenant(@RequestParam String valeur) { return vehiculeService.rechercherMarqueContenant(valeur); }

    @GetMapping("/recherche/modele-commence-par")
    public List<Vehicule> rechercherModeleCommencantPar(@RequestParam String valeur) { return vehiculeService.rechercherModeleCommencantPar(valeur); }

    @GetMapping("/recherche/tarif-superieur")
    public List<Vehicule> rechercherTarifSuperieur(@RequestParam BigDecimal valeur) { return vehiculeService.rechercherTarifSuperieur(valeur); }

    @GetMapping("/recherche/tarif-inferieur")
    public List<Vehicule> rechercherTarifInferieur(@RequestParam BigDecimal valeur) { return vehiculeService.rechercherTarifInferieur(valeur); }

    @GetMapping("/recherche/tarif-superieur-ou-egal")
    public List<Vehicule> rechercherTarifSuperieurOuEgal(@RequestParam BigDecimal valeur) { return vehiculeService.rechercherTarifSuperieurOuEgal(valeur); }

    @GetMapping("/recherche/marque-et-statut")
    public List<Vehicule> rechercherParMarqueEtStatut(@RequestParam String marque, @RequestParam StatutVehicule statut) { return vehiculeService.rechercherParMarqueEtStatut(marque, statut); }

    @GetMapping("/recherche/deux-categories")
    public List<Vehicule> rechercherParDeuxCategories(@RequestParam CategorieVehicule categorie1, @RequestParam CategorieVehicule categorie2) { return vehiculeService.rechercherParDeuxCategories(categorie1, categorie2); }

    @GetMapping("/recherche/marque-et-tarif-maximal")
    public List<Vehicule> rechercherParMarqueEtTarifMaximal(@RequestParam String marque, @RequestParam BigDecimal tarif) { return vehiculeService.rechercherParMarqueEtTarifMaximal(marque, tarif); }

    @GetMapping("/recherche/disponibles-par-tarif-croissant")
    public List<Vehicule> rechercherDisponiblesParTarifCroissant() { return vehiculeService.rechercherDisponiblesParTarifCroissant(); }

    @GetMapping("/recherche/tarif-decroissant")
    public List<Vehicule> rechercherParTarifDecroissant() { return vehiculeService.rechercherParTarifDecroissant(); }
}
