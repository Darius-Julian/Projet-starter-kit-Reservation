package com.example.reservation_service.service;

import com.example.reservation_service.model.Reservation;
import com.example.reservation_service.model.StatutReservation;
import com.example.reservation_service.model.Trajet;
import com.example.reservation_service.repository.ReservationRepository;
import com.example.reservation_service.repository.TrajetRepository;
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
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private TrajetRepository trajetRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${notification.service.url}")
    private String notificationServiceUrl;

    @Transactional
    public Reservation creerReservation(Reservation reservation) {
        Trajet trajet = trajetRepository.findById(reservation.getTrajetId())
                .orElseThrow(() -> new RuntimeException("Trajet introuvable"));

        if (reservationRepository.existsByTrajetIdAndSiegeNumero(
                reservation.getTrajetId(), reservation.getSiegeNumero())) {
            throw new RuntimeException("Siège déjà réservé");
        }

        reservation.setReference("RES-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        reservation.setStatut(StatutReservation.EN_ATTENTE_PAIEMENT);

        Reservation saved = reservationRepository.save(reservation);
        envoyerNotification(saved);
        return saved;
    }

    @Transactional
    public Reservation confirmerReservation(Long id) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable"));
        r.setStatut(StatutReservation.CONFIRMEE);
        return reservationRepository.save(r);
    }

    @Transactional
    public Reservation annulerReservation(Long id) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable"));
        r.setStatut(StatutReservation.ANNULEE);
        return reservationRepository.save(r);
    }

    public List<Reservation> listerToutes() {
        return reservationRepository.findAll();
    }

    public List<Reservation> parUtilisateur(Long utilisateurId) {
        return reservationRepository.findByUtilisateurId(utilisateurId);
    }

    public Optional<Reservation> trouverParId(Long id) {
        return reservationRepository.findById(id);
    }

    private void envoyerNotification(Reservation reservation) {
        try {
            Map<String, Object> body = new HashMap<>();
            body.put("utilisateurId", reservation.getUtilisateurId());
            body.put("type", "EMAIL");
            body.put("message", "Réservation " + reservation.getReference() + " créée avec succès.");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            restTemplate.postForObject(notificationServiceUrl + "/api/notifications",
                    new HttpEntity<>(body, headers), Object.class);
        } catch (Exception e) {
            System.err.println("Erreur notification : " + e.getMessage());
        }
    }
}
