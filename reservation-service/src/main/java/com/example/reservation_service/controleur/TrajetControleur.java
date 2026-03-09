package com.example.reservation_service.controleur;

import com.example.reservation_service.model.Trajet;
import com.example.reservation_service.service.TrajetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trajets")
@CrossOrigin(origins = "*")
public class TrajetControleur {

    @Autowired
    private TrajetService trajetService;

    @PostMapping
    public ResponseEntity<Trajet> creer(@RequestBody Trajet trajet) {
        return ResponseEntity.ok(trajetService.creer(trajet));
    }

    @GetMapping
    public ResponseEntity<List<Trajet>> listerTous() {
        return ResponseEntity.ok(trajetService.listerTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trajet> trouverParId(@PathVariable Long id) {
        return trajetService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trajet> modifier(@PathVariable Long id, @RequestBody Trajet trajet) {
        return ResponseEntity.ok(trajetService.modifier(id, trajet));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        trajetService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
