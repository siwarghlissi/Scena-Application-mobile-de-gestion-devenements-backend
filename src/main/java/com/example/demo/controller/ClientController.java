package com.example.demo.controller;

import com.example.demo.model.Client;
import com.example.demo.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    // Enregistrement (Register)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Client client) {
        try {
            Optional<Client> existingClient = clientService.getClientByEmail(client.getEmail());
            if (existingClient.isPresent()) {
                return ResponseEntity.badRequest().body("Cet email est déjà utilisé.");
            }

            Client registeredClient = clientService.registerClient(client);
            return ResponseEntity.status(HttpStatus.CREATED).body(registeredClient);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'enregistrement du client: " + e.getMessage());
        }
    }

    // Connexion (Login)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Client client) {
        if (client.getEmail() == null || client.getMotp() == null) {
            return ResponseEntity.badRequest().body("Email et mot de passe sont requis");
        }

        Optional<Client> foundClient = clientService.loginClient(client.getEmail(), client.getMotp());

        if (foundClient.isPresent()) {
            return ResponseEntity.ok(foundClient.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email ou mot de passe incorrect.");
        }
    }
}
