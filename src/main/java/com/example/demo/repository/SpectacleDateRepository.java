package com.example.demo.repository;

import com.example.demo.model.SpectacleDate;
import com.example.demo.model.Spectacle;
import com.example.demo.model.Lieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface SpectacleDateRepository extends JpaRepository<SpectacleDate, Long> {
    // Find dates by spectacle
    List<SpectacleDate> findBySpectacle(Spectacle spectacle);
    
    // Find dates by spectacle ID
    List<SpectacleDate> findBySpectacle_IdSpec(Long idSpec);
    
    // Find dates by venue
    List<SpectacleDate> findByLieu(Lieu lieu);
    
    // Find dates by venue ID
    List<SpectacleDate> findByLieu_IdLieu(Long idLieu);
    
    // Find dates after a certain date
    List<SpectacleDate> findByDateAfter(Date date);
    
    // Find dates between range
    List<SpectacleDate> findByDateBetween(Date startDate, Date endDate);
    
    // Find dates by date and venue
    List<SpectacleDate> findByDateAndLieu(Date date, Lieu lieu);
    
    // Custom query for upcoming shows at a specific venue
    @Query("SELECT sd FROM SpectacleDate sd WHERE sd.lieu.idLieu = :lieuId AND sd.date >= CURRENT_DATE ORDER BY sd.date ASC")
    List<SpectacleDate> findUpcomingShowsByVenue(Long lieuId);
    
    // Custom query to find all upcoming shows
    @Query("SELECT sd FROM SpectacleDate sd WHERE sd.date >= CURRENT_DATE ORDER BY sd.date ASC")
    List<SpectacleDate> findAllUpcomingShows();
}