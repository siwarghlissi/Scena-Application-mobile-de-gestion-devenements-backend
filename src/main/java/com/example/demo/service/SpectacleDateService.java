package com.example.demo.service;

import com.example.demo.model.SpectacleDate;
import com.example.demo.model.Spectacle;
import com.example.demo.model.Lieu;
import com.example.demo.repository.SpectacleDateRepository;
import com.example.demo.repository.SpectacleRepository;
import com.example.demo.repository.LieuRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class SpectacleDateService {
    private final SpectacleDateRepository spectacleDateRepository;
    private final SpectacleRepository spectacleRepository;
    private final LieuRepository lieuRepository;
    
    @Autowired
    public SpectacleDateService(
            SpectacleDateRepository spectacleDateRepository,
            SpectacleRepository spectacleRepository,
            LieuRepository lieuRepository) {
        this.spectacleDateRepository = spectacleDateRepository;
        this.spectacleRepository = spectacleRepository;
        this.lieuRepository = lieuRepository;
    }
    
    // Get all spectacle dates
    public List<SpectacleDate> getAllSpectacleDates() {
        return spectacleDateRepository.findAll();
    }
    
    // Get spectacle date by ID
    public SpectacleDate getSpectacleDateById(Long id) {
        return spectacleDateRepository.findById(id).orElse(null);
    }
    
    
    
    // Get all dates for a specific spectacle
    public List<SpectacleDate> getDatesBySpectacleId(Long spectacleId) {
        return spectacleDateRepository.findBySpectacle_IdSpec(spectacleId);
    }
    
    // Get all spectacles at a specific venue
    public List<SpectacleDate> getDatesByLieuId(Long lieuId) {
        return spectacleDateRepository.findByLieu_IdLieu(lieuId);
    }
    
    // Get all upcoming shows
    public List<SpectacleDate> getAllUpcomingShows() {
        return spectacleDateRepository.findAllUpcomingShows();
    }
    
    // Get upcoming shows at a specific venue
    public List<SpectacleDate> getUpcomingShowsByVenue(Long lieuId) {
        return spectacleDateRepository.findUpcomingShowsByVenue(lieuId);
    }
    
    // Get shows between date range
    public List<SpectacleDate> getShowsBetweenDates(String startDateStr, String endDateStr) throws ParseException {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        Date startDate = formatter.parse(startDateStr);
        Date endDate = formatter.parse(endDateStr);
        return spectacleDateRepository.findByDateBetween(startDate, endDate);
    }
    
    
    
    
}