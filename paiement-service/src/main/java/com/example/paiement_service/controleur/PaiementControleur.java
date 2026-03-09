package com.example.paiement_service.controleur;

import com.example.paiement_service.model.Paiement;
import com.example.paiement_service.service.PaiementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@CrossOrigin(origins = "*")
public class PaiementControleur {

    @Autowired
    private PaiementService paiementService;

    @PostMapping
    public ResponseEntity<Paiement> initier(@RequestBody Paiement paiement) {
        return ResponseEntity.ok(paiementService.initierPaiement(paiement));
    }

    @GetMapping
    public ResponseEntity<List<Paiement>> listerTous() {
        return ResponseEntity.ok(paiementService.listerTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paiement> trouverParId(@PathVariable Long id) {
        return paiementService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<List<Paiement>> parReservation(@PathVariable Long reservationId) {
        return ResponseEntity.ok(paiementService.parReservation(reservationId));
    }

    @PutMapping("/{id}/valider")
    public ResponseEntity<Paiement> valider(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.validerPaiement(id));
    }

    @PutMapping("/{id}/refuser")
    public ResponseEntity<Paiement> refuser(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.refuserPaiement(id));
    }
}
