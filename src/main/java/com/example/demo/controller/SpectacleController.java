package com.example.demo.controller;

import com.example.demo.model.Spectacle;
import com.example.demo.service.SpectacleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/spectacles")
public class SpectacleController {

    private final SpectacleService service;

    public SpectacleController(SpectacleService service) {
        this.service = service;
    }

    @GetMapping
    public List<Spectacle> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Spectacle getById(@PathVariable Long id) {
        return service.getById(id);
    }

    

    

    @GetMapping("/searchByTitle")
    public List<Spectacle> searchByTitle(@RequestParam String titre) {
        return service.searchByTitle(titre);
    }

    @GetMapping("/searchByDate")
    public List<Spectacle> searchByDate(@RequestParam String date) {
        return service.searchByDate(date);
    }

    @GetMapping("/searchByLieu")
    public List<Spectacle> searchByLieu(@RequestParam String lieu) {
        return service.searchByLieu(lieu);
    }
}
