package com.example.LLD.Entity;

import jakarta.persistence.*;


@Entity
public class showSeat  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @ManyToOne
    Show show;

    @ManyToOne
    Seat seat;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public com.example.LLD.Entity.showSeatState getShowSeatState() {
        return showSeatState;
    }

    public void setShowSeatState(com.example.LLD.Entity.showSeatState showSeatState) {
        this.showSeatState = showSeatState;
    }

    @Enumerated
    showSeatState showSeatState;
}

