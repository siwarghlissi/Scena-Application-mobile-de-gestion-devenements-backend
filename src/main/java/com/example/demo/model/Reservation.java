package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "spectacle_id")
    private Spectacle spectacle;

    @Column(name = "category")
    private String category;

    @Column(name = "price")
    private double price;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @Column(name = "number_of_persons")
    private int numberOfPersons;

    @Column(name = "status")
    private String status;

    @Column(name = "reservation_date")
    private LocalDate reservationDate; // Utilisation de LocalDate

    public Reservation() {}

    public Reservation(Spectacle spectacle, String category, double price, String firstName,
                       String lastName, String email, int numberOfPersons,
                       String status, LocalDate reservationDate) {
        this.spectacle = spectacle;
        this.category = category;
        this.price = price;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.numberOfPersons = numberOfPersons;
        this.status = status;
        this.reservationDate = reservationDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Spectacle getSpectacle() { return spectacle; }
    public void setSpectacle(Spectacle spectacle) { this.spectacle = spectacle; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getNumberOfPersons() { return numberOfPersons; }
    public void setNumberOfPersons(int numberOfPersons) { this.numberOfPersons = numberOfPersons; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getReservationDate() { return reservationDate; }
    public void setReservationDate(LocalDate reservationDate) { this.reservationDate = reservationDate; }

    public double getTotalPrice() {
        return price * numberOfPersons;
    }
}
