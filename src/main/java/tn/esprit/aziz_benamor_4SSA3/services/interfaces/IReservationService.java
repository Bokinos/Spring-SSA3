package tn.esprit.aziz_benamor_4SSA3.services.interfaces;

import tn.esprit.aziz_benamor_4SSA3.entities.Reservation;

import java.util.List;

public interface IReservationService {
    public Reservation ajouterReservation(Reservation r);
    public Reservation updateReservation (Reservation r);
    public void deleteReservation (Long id);
    public Reservation getReservation (Long id);
    public List<Reservation> getReservations();
    List<Reservation> rechercherDebutApres(java.time.LocalDate date);
    List<Reservation> rechercherFinAvant(java.time.LocalDate date);
}
