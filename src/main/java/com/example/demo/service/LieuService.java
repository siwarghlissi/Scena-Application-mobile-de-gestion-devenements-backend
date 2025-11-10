// LieuService.java
package com.example.demo.service;

import com.example.demo.model.Lieu;
import com.example.demo.repository.LieuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LieuService {

    private final LieuRepository repo;

    public LieuService(LieuRepository repo) {
        this.repo = repo;
    }

    public List<Lieu> getAll() {
        return repo.findAll();
    }

    public Lieu getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Lieu save(Lieu lieu) {
        return repo.save(lieu);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
