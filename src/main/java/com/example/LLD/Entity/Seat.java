package com.example.LLD.Entity;
import jakarta.persistence.*;

@Entity
public class Seat {

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    int seatNumber;
    @Enumerated(EnumType.STRING)
    SeatType seatType;

}
