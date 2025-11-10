package com.example.demo.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.model.TicketCategory;
import com.example.demo.model.Spectacle;

@Repository
public interface TicketCategoryRepository extends JpaRepository<TicketCategory, Long> {
    List<TicketCategory> findBySpectacle(Spectacle spectacle);
    List<TicketCategory> findBySpectacleIdSpec(Long idSpec); // si vous voulez cibler par l’ID directement
}
