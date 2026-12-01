package tn.esprit.aziz_benamor_4SSA3.services.interfaces;

import tn.esprit.aziz_benamor_4SSA3.entities.Vehicule;
import tn.esprit.aziz_benamor_4SSA3.entities.CategorieVehicule;
import tn.esprit.aziz_benamor_4SSA3.entities.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public interface IVehiculeService {
    public Vehicule ajouterVehicule(Vehicule v);
    public Vehicule updateVehicule (Vehicule v);
    public void deleteVehicule (Long id);
    public Vehicule getVehicule (Long id);
    public Set<Vehicule> getVehicules();
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);
    List<Vehicule> rechercherParStatut(StatutVehicule statut);
    List<Vehicule> rechercherMarqueContenant(String marque);
    List<Vehicule> rechercherModeleCommencantPar(String modele);
    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);
    List<Vehicule> rechercherTarifInferieur(BigDecimal tarif);
    List<Vehicule> rechercherTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> rechercherParDeuxCategories(CategorieVehicule categorie1, CategorieVehicule categorie2);
    List<Vehicule> rechercherParMarqueEtTarifMaximal(String marque, BigDecimal tarif);
    List<Vehicule> rechercherDisponiblesParTarifCroissant();
    List<Vehicule> rechercherParTarifDecroissant();
}
