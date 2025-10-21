package com.example.LLD.Entity;




import jakarta.persistence.*;

import java.util.List;

@Entity
public class Auditorium {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    public List<AuditoriumFeatures> getFeatures() {
        return features;
    }

    public void setFeatures(List<AuditoriumFeatures> features) {
        this.features = features;
    }

    public Theater getTheater() {
        return theater;
    }

    public void setTheater(Theater theater) {
        this.theater = theater;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @OneToMany()
    List<Seat> seats;
    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    int capacity;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    List<AuditoriumFeatures> features;

    @ManyToOne
    Theater theater;
}
