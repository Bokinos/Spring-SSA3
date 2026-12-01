package tn.esprit.aziz_benamor_4SSA3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.aziz_benamor_4SSA3.entities.Reservation;
import tn.esprit.aziz_benamor_4SSA3.repositories.ReservationRepository;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IReservationService;

import java.util.List;
import java.time.LocalDate;

@AllArgsConstructor
@Service
public class ReservationServiceImpl implements IReservationService {

    ReservationRepository reservationRepository;

    @Override
    public Reservation ajouterReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public Reservation updateReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id).get();
    }

    @Override
    public List<Reservation> getReservations() {
        return reservationRepository.findAll();
    }

    @Override public List<Reservation> rechercherDebutApres(LocalDate date) { return reservationRepository.findByDateDebutAfter(date); }
    @Override public List<Reservation> rechercherFinAvant(LocalDate date) { return reservationRepository.findByDateFinBefore(date); }
}
