package tn.esprit.aziz_benamor_4SSA3.services.interfaces;

import tn.esprit.aziz_benamor_4SSA3.entities.Vehicule;

import java.util.List;
import java.util.Set;

public interface IVehiculeService {
    public Vehicule ajouterVehicule(Vehicule v);
    public Vehicule updateVehicule (Vehicule v);
    public void deleteVehicule (Long id);
    public Vehicule getVehicule (Long id);
    public Set<Vehicule> getVehicules();
}
