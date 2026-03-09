package com.example.auth_service.controleur;

import com.example.auth_service.model.Utilisateur;
import com.example.auth_service.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthControleur {

    @Autowired
    private UtilisateurService utilisateurService;

    @PostMapping("/inscrire")
    public ResponseEntity<Utilisateur> inscrire(@RequestBody Utilisateur utilisateur) {
        return ResponseEntity.ok(utilisateurService.inscrire(utilisateur));
    }

    @PostMapping("/connecter")
    public ResponseEntity<Utilisateur> connecter(@RequestBody Map<String, String> credentials) {
        return ResponseEntity.ok(utilisateurService.connecter(
                credentials.get("email"),
                credentials.get("motDePasse")
        ));
    }

    @GetMapping("/utilisateurs")
    public ResponseEntity<List<Utilisateur>> listerTous() {
        return ResponseEntity.ok(utilisateurService.listerTous());
    }

    @GetMapping("/utilisateurs/{id}")
    public ResponseEntity<Utilisateur> trouverParId(@PathVariable Long id) {
        return utilisateurService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/utilisateurs/{id}")
    public ResponseEntity<Utilisateur> modifier(@PathVariable Long id, @RequestBody Utilisateur utilisateur) {
        return ResponseEntity.ok(utilisateurService.modifier(id, utilisateur));
    }

    @DeleteMapping("/utilisateurs/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        utilisateurService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
