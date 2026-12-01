package tn.esprit.aziz_benamor_4SSA3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.aziz_benamor_4SSA3.entities.Maintenance;
import tn.esprit.aziz_benamor_4SSA3.repositories.MaintenanceRepository;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IMaintenanceService;

import java.util.List;
import java.time.LocalDate;

@AllArgsConstructor
@Service
public class MaintenanceServiceImpl implements IMaintenanceService {

    MaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance ajouterMaintenance(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public Maintenance updateMaintenance(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }

    @Override
    public Maintenance getMaintenance(Long id) {
        return maintenanceRepository.findById(id).get();
    }

    @Override
    public List<Maintenance> getMaintenances() {
        return maintenanceRepository.findAll();
    }

    @Override public List<Maintenance> rechercherFinEntre(LocalDate dateDebut, LocalDate dateFin) {
        return maintenanceRepository.findByDateFinBetween(dateDebut, dateFin);
    }
}
