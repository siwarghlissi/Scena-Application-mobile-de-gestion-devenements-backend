package com.example.demo.service;

import com.example.demo.model.Spectacle;
import com.example.demo.repository.SpectacleRepository;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.List;

@Service
public class SpectacleService {

    private final SpectacleRepository repo;

    public SpectacleService(SpectacleRepository repo) {
        this.repo = repo;
    }

    public List<Spectacle> getAll() {
        return repo.findAll();
    }

    public Spectacle getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Spectacle save(Spectacle spectacle) {
        return repo.save(spectacle);
    }

    

    public List<Spectacle> searchByTitle(String titre) {
        return repo.findByTitreContainingIgnoreCase(titre);
    }

    public List<Spectacle> searchByDate(String date) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date parsedDate = formatter.parse(date);
            return repo.findByDateS(parsedDate);
        } catch (Exception e) {
            // Log l'erreur ici si besoin
            return List.of(); // Retourne une liste vide en cas d'erreur
        }
    }

    public List<Spectacle> searchByLieu(String nomLieu) {
        return repo.findByLieu_NomLieuContainingIgnoreCase(nomLieu);
    }
}