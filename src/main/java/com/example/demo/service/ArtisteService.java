
package com.example.demo.service;


import com.example.demo.model.Artiste;
import com.example.demo.repository.ArtisteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtisteService {

    private final ArtisteRepository repo;

    public ArtisteService(ArtisteRepository repo) {
        this.repo = repo;
    }

    public List<Artiste> getAll() {
        return repo.findAll();
    }

    public Artiste getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Artiste save(Artiste artiste) {
        return repo.save(artiste);
    }

    
}
