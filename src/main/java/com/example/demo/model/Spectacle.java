package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;


import jakarta.persistence.*;

import java.util.Date;


import java.util.ArrayList;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;



@Entity
@Table (name="spectacle")
public class Spectacle {
    @Id
    @Column(name = "idSpec")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSpec;
    @Column(name = "titre")
    private String titre;
    
    @Column(name = "dureeS")
    private double dureeS;
    @Column(name = "nbrSpectateur")
    private int nbrSpectateur;
    @Column(name = "img")
    private String img;
    @Column(name = "lienSiteOff")
    private String lienSiteOff;

    
    @Column(name = "description")
    private String description;
    
    @ManyToOne
    @JoinColumn(name = "idLieu")
    private Lieu lieu;

    @ManyToOne
    @JoinColumn(name = "idArtiste")
    private Artiste artiste;
    
    @OneToMany(mappedBy = "spectacle", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<SpectacleDate> dates;

   

    public Spectacle() {}

    // Getters/Setters
    public Long getIdSpec() { return idSpec; }
    public void setIdSpec(Long idSpec) { this.idSpec = idSpec; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    

    public double getDureeS() { return dureeS; }
    public void setDureeS(double dureeS) { this.dureeS = dureeS; }

    public int getNbrSpectateur() { return nbrSpectateur; }
    public void setNbrSpectateur(int nbrSpectateur) { this.nbrSpectateur = nbrSpectateur; }

    public String getImg() { return img; }
    public void setImg(String img) { this.img = img; }

    public String getLienSiteOff() { return lienSiteOff; }
    public void setLienSiteOff(String lienSiteOff) { this.lienSiteOff = lienSiteOff; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Artiste getArtiste() { return artiste; }
    public void setArtiste(Artiste artiste) { this.artiste = artiste; }
    
    public List<SpectacleDate> getDates() { return dates; }
    public void setDates(List<SpectacleDate> dates) { this.dates = dates; }
}
