package com.example.reservation_service.service;

import com.example.reservation_service.model.Trajet;
import com.example.reservation_service.repository.TrajetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrajetService {

    @Autowired
    private TrajetRepository trajetRepository;

    public Trajet creer(Trajet trajet) {
        return trajetRepository.save(trajet);
    }

    public List<Trajet> listerTous() {
        return trajetRepository.findAll();
    }

    public Optional<Trajet> trouverParId(Long id) {
        return trajetRepository.findById(id);
    }

    public Trajet modifier(Long id, Trajet data) {
        Trajet existant = trajetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trajet introuvable"));
        existant.setDepart(data.getDepart());
        existant.setArrivee(data.getArrivee());
        existant.setHeureDepart(data.getHeureDepart());
        existant.setPrix(data.getPrix());
        existant.setCapacite(data.getCapacite());
        return trajetRepository.save(existant);
    }

    public void supprimer(Long id) {
        trajetRepository.deleteById(id);
    }
}
