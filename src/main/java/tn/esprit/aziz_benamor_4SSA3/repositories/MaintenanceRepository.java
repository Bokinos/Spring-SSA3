package tn.esprit.aziz_benamor_4SSA3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.aziz_benamor_4SSA3.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);
}
