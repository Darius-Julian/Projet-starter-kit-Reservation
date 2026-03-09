package com.example.reservation_service.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "trajets")
public class Trajet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String depart;
    private String arrivee;

    @Temporal(TemporalType.TIMESTAMP)
    private Date heureDepart;

    private Integer prix;
    private Integer capacite;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDepart() { return depart; }
    public void setDepart(String depart) { this.depart = depart; }

    public String getArrivee() { return arrivee; }
    public void setArrivee(String arrivee) { this.arrivee = arrivee; }

    public Date getHeureDepart() { return heureDepart; }
    public void setHeureDepart(Date heureDepart) { this.heureDepart = heureDepart; }

    public Integer getPrix() { return prix; }
    public void setPrix(Integer prix) { this.prix = prix; }

    public Integer getCapacite() { return capacite; }
    public void setCapacite(Integer capacite) { this.capacite = capacite; }
}
