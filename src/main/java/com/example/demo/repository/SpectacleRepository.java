package com.example.demo.repository;

import com.example.demo.model.Spectacle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface SpectacleRepository extends JpaRepository<Spectacle, Long> {

    List<Spectacle> findByTitreContainingIgnoreCase(String titre);

 // Find spectacles with dates on a specific date
    @Query("SELECT DISTINCT s FROM Spectacle s JOIN s.dates d WHERE DATE(d.date) = DATE(:date)")
    List<Spectacle> findByDateS(Date date);

    List<Spectacle> findByLieu_NomLieuContainingIgnoreCase(String nomLieu);

    
 // Find spectacles with upcoming dates
    @Query("SELECT DISTINCT s FROM Spectacle s JOIN s.dates d WHERE d.date >= CURRENT_DATE ORDER BY s.titre")
    List<Spectacle> findWithUpcomingDates();
    

}
