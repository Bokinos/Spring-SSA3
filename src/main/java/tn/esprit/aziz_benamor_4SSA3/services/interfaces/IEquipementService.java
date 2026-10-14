package tn.esprit.aziz_benamor_4SSA3.services.interfaces;

import tn.esprit.aziz_benamor_4SSA3.entities.Equipement;

import java.util.List;

public interface IEquipementService {
    public Equipement ajouterEquipement(Equipement e);
    public Equipement updateEquipement(Equipement e);
    public void deleteEquipement(Long id);
    public Equipement getEquipement(Long id);
    public List<Equipement> getEquipements();
}
