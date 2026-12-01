package tn.esprit.aziz_benamor_4SSA3.services.impls;

import lombok.AllArgsConstructor;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.aziz_benamor_4SSA3.entities.Agence;
import tn.esprit.aziz_benamor_4SSA3.entities.Equipement;
import tn.esprit.aziz_benamor_4SSA3.entities.Vehicule;
import tn.esprit.aziz_benamor_4SSA3.repositories.AgenceRepository;
import tn.esprit.aziz_benamor_4SSA3.repositories.EquipementRepository;
import tn.esprit.aziz_benamor_4SSA3.repositories.VehiculeRepository;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IVehiculeService;

import java.util.Set;
import java.util.HashSet;
import java.math.BigDecimal;
import tn.esprit.aziz_benamor_4SSA3.entities.CategorieVehicule;
import tn.esprit.aziz_benamor_4SSA3.entities.StatutVehicule;
import java.util.List;

@AllArgsConstructor
@Service
public class VehiculeServiceImpl implements IVehiculeService {

    VehiculeRepository vehiculeRepository;
    AgenceRepository agenceRepository;
    EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule updateVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return vehiculeRepository.findById(id).get();
    }

    @Override
    public Set<Vehicule> getVehicules() {
        return Set.copyOf(vehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable"));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable"));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable"));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable"));
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }
        vehicule.getEquipements().add(equipement);
        if (equipement.getVehicules() == null) {
            equipement.setVehicules(new HashSet<>());
        }
        equipement.getVehicules().add(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable"));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable"));
        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().remove(equipement);
        }
        if (equipement.getVehicules() != null) {
            equipement.getVehicules().remove(vehicule);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override public List<Vehicule> rechercherParMarque(String marque) { return vehiculeRepository.findByMarque(marque); }
    @Override public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) { return vehiculeRepository.findByCategorie(categorie); }
    @Override public List<Vehicule> rechercherParStatut(StatutVehicule statut) { return vehiculeRepository.findByStatut(statut); }
    @Override public List<Vehicule> rechercherMarqueContenant(String marque) { return vehiculeRepository.findByMarqueContaining(marque); }
    @Override public List<Vehicule> rechercherModeleCommencantPar(String modele) { return vehiculeRepository.findByModeleStartingWith(modele); }
    @Override public List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif) { return vehiculeRepository.findByTarifJournalierGreaterThan(tarif); }
    @Override public List<Vehicule> rechercherTarifInferieur(BigDecimal tarif) { return vehiculeRepository.findByTarifJournalierLessThan(tarif); }
    @Override public List<Vehicule> rechercherTarifSuperieurOuEgal(BigDecimal tarif) { return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif); }
    @Override public List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut) { return vehiculeRepository.findByMarqueAndStatut(marque, statut); }
    @Override public List<Vehicule> rechercherParDeuxCategories(CategorieVehicule categorie1, CategorieVehicule categorie2) { return vehiculeRepository.findByCategorieOrCategorie(categorie1, categorie2); }
    @Override public List<Vehicule> rechercherParMarqueEtTarifMaximal(String marque, BigDecimal tarif) { return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif); }
    @Override public List<Vehicule> rechercherDisponiblesParTarifCroissant() { return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE); }
    @Override public List<Vehicule> rechercherParTarifDecroissant() { return vehiculeRepository.findAllByOrderByTarifJournalierDesc(); }
}
