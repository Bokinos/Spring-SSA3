package tn.esprit.aziz_benamor_4SSA3.services.impls;

import lombok.AllArgsConstructor;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.aziz_benamor_4SSA3.entities.Agence;
import tn.esprit.aziz_benamor_4SSA3.entities.Employe;
import tn.esprit.aziz_benamor_4SSA3.repositories.AgenceRepository;
import tn.esprit.aziz_benamor_4SSA3.repositories.EmployeRepository;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IEmployeService;

import java.util.List;

@AllArgsConstructor
@Service
public class EmployeServiceImpl implements IEmployeService {

    EmployeRepository employeRepository;
    AgenceRepository agenceRepository;

    @Override
    public Employe ajouterEmploye(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public Employe updateEmploye(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public void deleteEmploye(Long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public Employe getEmploye(Long id) {
        return employeRepository.findById(id).get();
    }

    @Override
    public List<Employe> getEmployes() {
        return employeRepository.findAll();
    }

    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable"));
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable"));
        if (employe.getAgence() != null) {
            throw new IllegalStateException("L'employe doit etre desaffecte avant un transfert");
        }
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable"));
        employe.setAgence(agence);
        return employeRepository.save(employe);
    }
}
