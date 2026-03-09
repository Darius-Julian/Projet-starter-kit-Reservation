package com.example.reservation_service.repository;

import com.example.reservation_service.model.Reservation;
import com.example.reservation_service.model.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUtilisateurId(Long utilisateurId);
    List<Reservation> findByTrajetId(Long trajetId);
    List<Reservation> findByStatut(StatutReservation statut);
    boolean existsByTrajetIdAndSiegeNumero(Long trajetId, Integer siegeNumero);
}
