package com.example.auth_service.service;

import com.example.auth_service.model.RoleUtilisateur;
import com.example.auth_service.model.Utilisateur;
import com.example.auth_service.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // INSCRIPTION
    public Utilisateur inscrire(Utilisateur utilisateur) {
        if (utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
            throw new RuntimeException("Email déjà utilisé : " + utilisateur.getEmail());
        }
        utilisateur.setMotDePasseHash(passwordEncoder.encode(utilisateur.getMotDePasseHash()));
        if (utilisateur.getRole() == null) utilisateur.setRole(RoleUtilisateur.CLIENT);
        return utilisateurRepository.save(utilisateur);
    }

    // CONNEXION
    public Utilisateur connecter(String email, String motDePasse) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable : " + email));
        if (!passwordEncoder.matches(motDePasse, utilisateur.getMotDePasseHash())) {
            throw new RuntimeException("Mot de passe incorrect");
        }
        return utilisateur;
    }

    // LISTER TOUS
    public List<Utilisateur> listerTous() {
        return utilisateurRepository.findAll();
    }

    // TROUVER PAR ID
    public Optional<Utilisateur> trouverParId(Long id) {
        return utilisateurRepository.findById(id);
    }

    // SUPPRIMER
    public void supprimer(Long id) {
        utilisateurRepository.deleteById(id);
    }

    // MODIFIER
    public Utilisateur modifier(Long id, Utilisateur data) {
        Utilisateur existant = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        existant.setNom(data.getNom());
        existant.setEmail(data.getEmail());
        if (data.getMotDePasseHash() != null && !data.getMotDePasseHash().isEmpty()) {
            existant.setMotDePasseHash(passwordEncoder.encode(data.getMotDePasseHash()));
        }
        if (data.getRole() != null) existant.setRole(data.getRole());
        return utilisateurRepository.save(existant);
    }
}
