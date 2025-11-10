// LieuController.java
package com.example.demo.controller;

import com.example.demo.model.Lieu;
import com.example.demo.service.LieuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lieux")
public class LieuController {

    private final LieuService service;

    public LieuController(LieuService service) {
        this.service = service;
    }

    @GetMapping
    public List<Lieu> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Lieu getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Lieu create(@RequestBody Lieu lieu) {
        return service.save(lieu);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
