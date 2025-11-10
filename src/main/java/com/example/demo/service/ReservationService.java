package com.example.demo.service;

import com.example.demo.model.Reservation;
import com.example.demo.model.Spectacle;
import com.example.demo.repository.ReservationRepository;
import com.example.demo.repository.SpectacleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public Reservation create(Reservation reservation) {
        return repository.save(reservation);
    }

    public Reservation getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Reservation> getBySpectacleId(Long idSpec) {
        return repository.findBySpectacleIdSpec(idSpec);
    }

    public List<Reservation> getByEmail(String email) {
        return repository.findByEmail(email);
    }
}
