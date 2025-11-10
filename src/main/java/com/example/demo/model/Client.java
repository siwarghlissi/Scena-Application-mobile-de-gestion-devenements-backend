package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "client") // correspond au nom réel de la table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idClt")
    private Long idClt;

    @Column(name = "nomClt", nullable = false)
    private String nomClt;

    @Column(name = "tel")
    private String tel;

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @Column(name = "motp", nullable = false)
    private String motp;

    // Getters et setters manuels si tu ne veux pas dépendre de Lombok

    public Long getIdClt() {
        return idClt;
    }

    public void setIdClt(Long idClt) {
        this.idClt = idClt;
    }

    public String getNomClt() {
        return nomClt;
    }

    public void setNomClt(String nomClt) {
        this.nomClt = nomClt;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotp() {
        return motp;
    }

    public void setMotp(String motp) {
        this.motp = motp;
    }
}
