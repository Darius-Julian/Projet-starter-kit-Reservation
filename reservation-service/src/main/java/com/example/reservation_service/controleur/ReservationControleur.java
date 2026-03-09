package com.example.reservation_service.controleur;

import com.example.reservation_service.model.Reservation;
import com.example.reservation_service.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationControleur {

    @Autowired
    private ReservationService reservationService;

    @PostMapping
    public ResponseEntity<Reservation> creer(@RequestBody Reservation reservation) {
        return ResponseEntity.ok(reservationService.creerReservation(reservation));
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> listerToutes() {
        return ResponseEntity.ok(reservationService.listerToutes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> trouverParId(@PathVariable Long id) {
        return reservationService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<List<Reservation>> parUtilisateur(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(reservationService.parUtilisateur(utilisateurId));
    }

    @PutMapping("/{id}/confirmer")
    public ResponseEntity<Reservation> confirmer(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.confirmerReservation(id));
    }

    @PutMapping("/{id}/annuler")
    public ResponseEntity<Reservation> annuler(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.annulerReservation(id));
    }
}
