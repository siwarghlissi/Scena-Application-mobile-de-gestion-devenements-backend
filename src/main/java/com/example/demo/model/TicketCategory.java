package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ticket_category")
public class TicketCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double price;
    private int total_seats;
    private int available_seats;

    @ManyToOne
    @JoinColumn(name = "spectacle_id")
    private Spectacle spectacle;

    public TicketCategory() {}

    public TicketCategory(String name, double price, int totalSeats, int availableSeats, Spectacle spectacle) {
        this.name = name;
        this.price = price;
        this.total_seats = totalSeats;
        this.available_seats = availableSeats;
        this.spectacle = spectacle;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getTotalSeats() { return total_seats; }
    public void setTotalSeats(int totalSeats) { this.total_seats = totalSeats; }

    public int getAvailableSeats() { return available_seats; }
    public void setAvailableSeats(int availableSeats) { this.available_seats = availableSeats; }

    public Spectacle getSpectacle() { return spectacle; }
    public void setSpectacle(Spectacle spectacle) { this.spectacle = spectacle; }
}
