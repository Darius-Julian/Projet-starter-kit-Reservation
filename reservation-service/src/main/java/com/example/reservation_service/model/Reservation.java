package com.example.reservation_service.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private Long utilisateurId;
    private Long trajetId;
    private Integer siegeNumero;

    @Enumerated(EnumType.STRING)
    private StatutReservation statut;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation;

    @PrePersist
    protected void onCreate() {
        this.dateCreation = new Date();
        if (this.statut == null) this.statut = StatutReservation.EN_ATTENTE_PAIEMENT;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public Long getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(Long utilisateurId) { this.utilisateurId = utilisateurId; }

    public Long getTrajetId() { return trajetId; }
    public void setTrajetId(Long trajetId) { this.trajetId = trajetId; }

    public Integer getSiegeNumero() { return siegeNumero; }
    public void setSiegeNumero(Integer siegeNumero) { this.siegeNumero = siegeNumero; }

    public StatutReservation getStatut() { return statut; }
    public void setStatut(StatutReservation statut) { this.statut = statut; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }
}
