package com.example.demo.model;


import jakarta.persistence.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "spectacle_date")
public class SpectacleDate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "idSpec")
    @JsonBackReference
    private Spectacle spectacle;

    
    @ManyToOne
    @JoinColumn(name = "idLieu")
    private Lieu lieu;
    
    @Column(name = "date")
    private Date date;
    
    @Column(name = "heure_debut")
    private double heureDebut;
    
    public SpectacleDate() {}
    
    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Spectacle getSpectacle() { return spectacle; }
    public void setSpectacle(Spectacle spectacle) { this.spectacle = spectacle; }
    
    public Lieu getLieu() { return lieu; }
    public void setLieu(Lieu lieu) { this.lieu = lieu; }
    
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    
    public double getHeureDebut() { return heureDebut; }
    public void setHeureDebut(double heureDebut) { this.heureDebut = heureDebut; }
}
