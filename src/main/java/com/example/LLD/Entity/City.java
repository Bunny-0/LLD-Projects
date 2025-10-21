package com.example.LLD.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity

public class City {
    @Override
    public String toString() {
        return "City{" +
                ", name='" + name + '\'' +
                ", pinCode=" + pinCode +
                ", theaters=" + theaters +
                '}';
    }


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    int id;
    String name;

    int pinCode;
    @OneToMany(fetch = FetchType.EAGER)
    List<Theater> theaters = new ArrayList<>();


    public City(String name, int pinCode) {
        this.name = name;
        this.pinCode = pinCode;

    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    public List<Theater> getTheaters() {
        return theaters;
    }

    public void setTheaters(List<Theater> theaters) {
        this.theaters = theaters;
    }

    public City() {

    }

    public int getPinCode() {
        return pinCode;
    }


}
