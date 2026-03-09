package com.example.notification_service.controleur;

import com.example.notification_service.model.Notification;
import com.example.notification_service.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationControleur {

    @Autowired
    private NotificationService notificationService;

    @PostMapping
    public ResponseEntity<Notification> envoyer(@RequestBody Notification notification) {
        return ResponseEntity.ok(notificationService.envoyer(notification));
    }

    @GetMapping
    public ResponseEntity<List<Notification>> listerToutes() {
        return ResponseEntity.ok(notificationService.listerToutes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Notification> trouverParId(@PathVariable Long id) {
        return notificationService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<List<Notification>> parUtilisateur(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(notificationService.parUtilisateur(utilisateurId));
    }
}
