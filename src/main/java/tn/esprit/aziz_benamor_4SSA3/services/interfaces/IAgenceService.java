package tn.esprit.aziz_benamor_4SSA3.services.interfaces;

import tn.esprit.aziz_benamor_4SSA3.entities.Agence;

import java.util.List;

public interface IAgenceService {
    public Agence ajouterAgence(Agence a);
    public Agence updateAgence (Agence a);
    public void deleteAgence (Long id);
    public Agence getAgence (Long id);
    public List<Agence> getAgences();
    List<Agence> rechercherParVille(String ville);
    List<Agence> rechercherNomSeTerminantPar(String suffixe);

}
