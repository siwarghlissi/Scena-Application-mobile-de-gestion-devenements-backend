package com.example.demo.service;

import com.example.demo.model.Client;
import com.example.demo.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    // Enregistrer un nouveau client
    public Client registerClient(Client client) {
        return clientRepository.save(client);
    }

    // Connexion d’un client
    public Optional<Client> loginClient(String email, String motp) {
        return clientRepository.findByEmailAndMotp(email, motp);
    }

    // Récupérer un client par email
    public Optional<Client> getClientByEmail(String email) {
        return clientRepository.findByEmail(email);
    }
}
