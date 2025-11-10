package com.example.demo.controller;

import com.example.demo.model.Reservation;
import com.example.demo.model.Spectacle;
import com.example.demo.service.ReservationService;
import com.example.demo.service.EmailService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;
    private final EmailService emailService;

    public ReservationController(ReservationService service, EmailService emailService) {
        this.service = service;
        this.emailService = emailService;
    }

    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
        Reservation savedReservation = service.create(reservation);

        // Génération d'un code de réservation statique (ex : UUID simplifié ou autre)
        String codeReservation = "RES-" + System.currentTimeMillis();

        // Création du contenu du mail
        String contenu = "Merci pour votre réservation !\n\n"
                + "Détails de votre réservation :\n"
                
                
                
                + "Code de réservation : " + codeReservation + "\n\n"
                + "À bientôt !";

        // Envoi de l'email
        emailService.envoyerEmailReservation(savedReservation.getEmail(), "Confirmation de réservation", contenu);

        return new ResponseEntity<>(savedReservation, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public Reservation getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/spectacle/{spectacleId}")
    public List<Reservation> getBySpectacle(@PathVariable Long idSpec) {
        return service.getBySpectacleId(idSpec);
    }

    @GetMapping("/client")
    public List<Reservation> getByEmail(@RequestParam String email) {
        return service.getByEmail(email);
    }
}
