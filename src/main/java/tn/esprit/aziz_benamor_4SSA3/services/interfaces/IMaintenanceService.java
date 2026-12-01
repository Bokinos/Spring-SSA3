package tn.esprit.aziz_benamor_4SSA3.services.interfaces;

import tn.esprit.aziz_benamor_4SSA3.entities.Maintenance;

import java.util.List;

public interface IMaintenanceService {
    public Maintenance ajouterMaintenance(Maintenance m);
    public Maintenance updateMaintenance(Maintenance m);
    public void deleteMaintenance(Long id);
    public Maintenance getMaintenance(Long id);
    public List<Maintenance> getMaintenances();
    List<Maintenance> rechercherFinEntre(java.time.LocalDate dateDebut, java.time.LocalDate dateFin);
}
