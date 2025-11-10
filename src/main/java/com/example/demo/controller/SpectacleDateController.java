package com.example.demo.controller;

import com.example.demo.model.SpectacleDate;
import com.example.demo.service.SpectacleDateService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/spectacle-dates")
public class SpectacleDateController {
    private final SpectacleDateService spectacleDateService;
    
    @Autowired
    public SpectacleDateController(SpectacleDateService spectacleDateService) {
        this.spectacleDateService = spectacleDateService;
    }
    
    // Get all spectacle dates
    @GetMapping
    public List<SpectacleDate> getAllSpectacleDates() {
        return spectacleDateService.getAllSpectacleDates();
    }
    
    // Get a spectacle date by ID
    @GetMapping("/{id}")
    public ResponseEntity<SpectacleDate> getSpectacleDateById(@PathVariable Long id) {
        SpectacleDate spectacleDate = spectacleDateService.getSpectacleDateById(id);
        if (spectacleDate != null) {
            return ResponseEntity.ok(spectacleDate);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
  
    // Get dates by spectacle ID
    @GetMapping("/spectacle/{spectacleId}")
    public List<SpectacleDate> getDatesBySpectacleId(@PathVariable Long spectacleId) {
        return spectacleDateService.getDatesBySpectacleId(spectacleId);
    }
    
    // Get dates by lieu ID
    @GetMapping("/lieu/{lieuId}")
    public List<SpectacleDate> getDatesByLieuId(@PathVariable Long lieuId) {
        return spectacleDateService.getDatesByLieuId(lieuId);
    }
    
    // Get upcoming shows
    @GetMapping("/upcoming")
    public List<SpectacleDate> getUpcomingShows() {
        return spectacleDateService.getAllUpcomingShows();
    }
    
    // Get upcoming shows by venue
    @GetMapping("/upcoming/lieu/{lieuId}")
    public List<SpectacleDate> getUpcomingShowsByVenue(@PathVariable Long lieuId) {
        return spectacleDateService.getUpcomingShowsByVenue(lieuId);
    }
    
    // Get shows between dates
    @GetMapping("/between-dates")
    public ResponseEntity<List<SpectacleDate>> getShowsBetweenDates(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            List<SpectacleDate> shows = spectacleDateService.getShowsBetweenDates(startDate, endDate);
            return ResponseEntity.ok(shows);
        } catch (ParseException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    
}