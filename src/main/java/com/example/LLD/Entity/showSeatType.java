package com.example.LLD.Entity;

import jakarta.persistence.*;


@Entity
public class showSeatType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @ManyToOne
    Show show;

    @Enumerated(EnumType.STRING)
    SeatType seatType;
    double fare;
}
