package com.example.demo.model;

import jakarta.persistence.*;



@Entity
@Table (name="lieu")
public class Lieu {
    @Id
    @Column(name = "idLieu")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLieu;
    @Column(name = "nomLieu")
    private String nomLieu;
    @Column(name = "adresse")
    private String adresse;
    @Column(name = "capacite")
    private int capacite;
    @Column(name = "lienGoogleMaps")
    private String lienGoogleMaps;

    public Lieu() {}

    // Getters/Setters
    public Long getIdLieu() { return idLieu; }
    public void setIdLieu(Long idLieu) { this.idLieu = idLieu; }

    public String getNomLieu() { return nomLieu; }
    public void setNomLieu(String nomLieu) { this.nomLieu = nomLieu; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }

    public String getLienGoogleMaps() { return lienGoogleMaps; }
    public void setLienGoogleMaps(String lienGoogleMaps) { this.lienGoogleMaps = lienGoogleMaps; }
}
