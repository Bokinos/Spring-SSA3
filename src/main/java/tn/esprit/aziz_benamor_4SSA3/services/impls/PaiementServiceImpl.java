package tn.esprit.aziz_benamor_4SSA3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.aziz_benamor_4SSA3.entities.Paiement;
import tn.esprit.aziz_benamor_4SSA3.repositories.PaiementRepository;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IPaiementService;

import java.util.List;

@AllArgsConstructor
@Service
public class PaiementServiceImpl implements IPaiementService {

    PaiementRepository paiementRepository;

    @Override
    public Paiement ajouterPaiement(Paiement p) {
        return paiementRepository.save(p);
    }

    @Override
    public Paiement updatePaiement(Paiement p) {
        return paiementRepository.save(p);
    }

    @Override
    public void deletePaiement(Long id) {
        paiementRepository.deleteById(id);
    }

    @Override
    public Paiement getPaiement(Long id) {
        return paiementRepository.findById(id).get();
    }

    @Override
    public List<Paiement> getPaiements() {
        return paiementRepository.findAll();
    }
}
