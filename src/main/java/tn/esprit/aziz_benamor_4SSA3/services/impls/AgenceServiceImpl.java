package tn.esprit.aziz_benamor_4SSA3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.aziz_benamor_4SSA3.entities.Agence;
import tn.esprit.aziz_benamor_4SSA3.repositories.AgenceRepository;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IAgenceService;

import java.util.List;
@AllArgsConstructor
@Service
public class AgenceServiceImpl implements IAgenceService {

    AgenceRepository agenceRepository;


    @Override
    public Agence ajouterAgence(Agence a) {
        return agenceRepository.save(a);
    }

    @Override
    public Agence updateAgence(Agence a) {
        return agenceRepository.save(a);
    }

    @Override
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Agence getAgence(Long id) {
        return agenceRepository.findById(id).get();
    }

    @Override
    public List<Agence> getAgences() {
        return agenceRepository.findAll();
    }

    @Override public List<Agence> rechercherParVille(String ville) { return agenceRepository.findByVille(ville); }
    @Override public List<Agence> rechercherNomSeTerminantPar(String suffixe) { return agenceRepository.findByNomEndingWith(suffixe); }
}
