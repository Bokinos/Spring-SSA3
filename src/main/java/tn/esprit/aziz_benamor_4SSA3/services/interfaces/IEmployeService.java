package tn.esprit.aziz_benamor_4SSA3.services.interfaces;

import tn.esprit.aziz_benamor_4SSA3.entities.Employe;

import java.util.List;

public interface IEmployeService {
    public Employe ajouterEmploye(Employe e);
    public Employe updateEmploye(Employe e);
    public void deleteEmploye(Long id);
    public Employe getEmploye(Long id);
    public List<Employe> getEmployes();
    public Employe desaffecterEmploye(Long idEmploye);
    public Employe affecterEmploye(Long idEmploye, Long idAgence);
}
