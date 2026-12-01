package tn.esprit.aziz_benamor_4SSA3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aziz_benamor_4SSA3.entities.Reservation;
import tn.esprit.aziz_benamor_4SSA3.services.interfaces.IReservationService;

import java.util.List;
import java.time.LocalDate;

@AllArgsConstructor
@RestController
@RequestMapping("/Reservation")
public class ReservationController {
    IReservationService reservationService;

    @PostMapping("/ajouter")
    public Reservation ajouterReservation(@RequestBody Reservation r) {
        return reservationService.ajouterReservation(r);
    }

    @PutMapping("/modifier")
    public Reservation updateReservation(@RequestBody Reservation r) {
        return reservationService.updateReservation(r);
    }

    @DeleteMapping("/suprimer/{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }

    @GetMapping("/get/{id}")
    public Reservation getReservation(@PathVariable Long id) {
        return reservationService.getReservation(id);
    }

    @GetMapping("/getAll")
    public List<Reservation> getReservations() {
        return reservationService.getReservations();
    }

    @GetMapping("/recherche/debut-apres")
    public List<Reservation> rechercherDebutApres(@RequestParam LocalDate date) { return reservationService.rechercherDebutApres(date); }

    @GetMapping("/recherche/fin-avant")
    public List<Reservation> rechercherFinAvant(@RequestParam LocalDate date) { return reservationService.rechercherFinAvant(date); }
}
