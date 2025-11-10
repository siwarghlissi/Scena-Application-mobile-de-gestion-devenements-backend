// ArtisteController.java
package com.example.demo.controller;

import com.example.demo.model.Artiste;
import com.example.demo.service.ArtisteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/artistes")
public class ArtisteController {

    private final ArtisteService service;

    public ArtisteController(ArtisteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Artiste> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Artiste getById(@PathVariable Long id) {
        return service.getById(id);
    }

    

   
}
