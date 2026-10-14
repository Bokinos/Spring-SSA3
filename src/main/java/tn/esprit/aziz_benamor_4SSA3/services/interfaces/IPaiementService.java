package tn.esprit.aziz_benamor_4SSA3.services.interfaces;

import tn.esprit.aziz_benamor_4SSA3.entities.Paiement;

import java.util.List;

public interface IPaiementService {
    public Paiement ajouterPaiement(Paiement p);
    public Paiement updatePaiement(Paiement p);
    public void deletePaiement(Long id);
    public Paiement getPaiement(Long id);
    public List<Paiement> getPaiements();
}
