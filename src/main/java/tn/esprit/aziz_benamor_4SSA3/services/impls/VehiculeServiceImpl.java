package tn.esprit.aziz_benamor_4SSA3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.aziz_benamor_4SSA3.entities.Vehicule;
import tn.esprit.aziz_benamor_4SSA3.repositories.VehiculeRepository;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IVehiculeService;

import java.util.Set;

@AllArgsConstructor
@Service
public class VehiculeServiceImpl implements IVehiculeService {

    VehiculeRepository vehiculeRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule updateVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return vehiculeRepository.findById(id).get();
    }

    @Override
    public Set<Vehicule> getVehicules() {
        return Set.copyOf(vehiculeRepository.findAll());
    }
}
