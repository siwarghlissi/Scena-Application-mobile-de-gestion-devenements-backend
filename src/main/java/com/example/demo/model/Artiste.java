package com.example.demo.model;



import jakarta.persistence.*;

@Entity
@Table (name="artiste")
public class Artiste {
    @Id
    @Column(name = "id_artiste")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idArt;
    @Column(name = "nomArt")
    private String nomArt;
    @Column(name = "prenomArt")
    private String prenomArt;
    @Column(name = "specialite")
    private String specialite;
    
    // Constructeur par défaut
    public Artiste() {
    }

    public Artiste(String nomArt, String prenomArt, String specialite) {
        this.nomArt = nomArt;
        this.prenomArt = prenomArt;
        this.specialite = specialite;
    }
    @Override
    public String toString() {
        return "Artiste{" +
               "idArt=" + idArt +
               ", nomArt='" + nomArt + '\'' +
               ", prenomArt='" + prenomArt + '\'' +
               ", specialite='" + specialite + '\'' +
               '}';
    }


    // Getters/Setters
    public Long getIdArt() { return idArt; }
    public void setIdArt(Long idArt) { this.idArt = idArt; }

    public String getNomArt() { return nomArt; }
    public void setNomArt(String nomArt) { this.nomArt = nomArt; }

    public String getPrenomArt() { return prenomArt; }
    public void setPrenomArt(String prenomArt) { this.prenomArt = prenomArt; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
}
