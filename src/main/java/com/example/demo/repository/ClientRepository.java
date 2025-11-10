package com.example.demo.repository;

import com.example.demo.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // Trouver un client par email
    Optional<Client> findByEmail(String email);

    // Trouver un client par email et mot de passe
    Optional<Client> findByEmailAndMotp(String email, String motp);

    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);
}
