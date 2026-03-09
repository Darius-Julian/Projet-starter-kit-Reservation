package com.example.paiement_service.service;

import com.example.paiement_service.model.Paiement;
import com.example.paiement_service.model.StatutPaiement;
import com.example.paiement_service.repository.PaiementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class PaiementService {

    @Autowired
    private PaiementRepository paiementRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${reservation.service.url}")
    private String reservationServiceUrl;

    @Value("${notification.service.url}")
    private String notificationServiceUrl;

    @Transactional
    public Paiement initierPaiement(Paiement paiement) {
        paiement.setStatut(StatutPaiement.EN_COURS);
        paiement.setReferenceTransaction("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        return paiementRepository.save(paiement);
    }

    @Transactional
    public Paiement validerPaiement(Long id) {
        Paiement p = paiementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable"));
        p.setStatut(StatutPaiement.ACCEPTE);
        Paiement saved = paiementRepository.save(p);
        confirmerReservation(p.getReservationId());
        envoyerNotification(p, "accepté");
        return saved;
    }

    @Transactional
    public Paiement refuserPaiement(Long id) {
        Paiement p = paiementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable"));
        p.setStatut(StatutPaiement.REFUSE);
        Paiement saved = paiementRepository.save(p);
        envoyerNotification(p, "refusé");
        return saved;
    }

    public List<Paiement> listerTous() {
        return paiementRepository.findAll();
    }

    public List<Paiement> parReservation(Long reservationId) {
        return paiementRepository.findByReservationId(reservationId);
    }

    public Optional<Paiement> trouverParId(Long id) {
        return paiementRepository.findById(id);
    }

    private void confirmerReservation(Long reservationId) {
        try {
            restTemplate.put(reservationServiceUrl + "/api/reservations/" + reservationId + "/confirmer", null);
        } catch (Exception e) {
            System.err.println("Erreur confirmation réservation : " + e.getMessage());
        }
    }

    private void envoyerNotification(Paiement paiement, String etat) {
        try {
            Map<String, Object> body = new HashMap<>();
            body.put("utilisateurId", 0);
            body.put("type", "EMAIL");
            body.put("message", "Paiement " + paiement.getReferenceTransaction() + " " + etat + ".");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            restTemplate.postForObject(notificationServiceUrl + "/api/notifications",
                    new HttpEntity<>(body, headers), Object.class);
        } catch (Exception e) {
            System.err.println("Erreur notification paiement : " + e.getMessage());
        }
    }
}
