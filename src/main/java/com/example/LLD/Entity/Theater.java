package com.example.LLD.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity

@Data
public class Theater {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return Address;
    }

//    public City getCity() {
//        return city;
//    }
//
//    public void setCity(City city) {
//        this.city = city;
//    }

    public void setAddress(String address) {
        Address = address;
    }

    public List<Show> getShowList() {
        return showList;
    }

    public void setShowList(List<Show> showList) {
        this.showList = showList;
    }

    public List<Auditorium> getAuditoriumList() {
        return auditoriumList;
    }

    public void setAuditoriumList(List<Auditorium> auditoriumList) {
        this.auditoriumList = auditoriumList;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String name;
    String Address;

//    @ManyToOne
//    City city;

    @OneToMany()
    List<Show> showList;

    @OneToMany(mappedBy = "theater", fetch = FetchType.EAGER)
    List<Auditorium> auditoriumList;

    @Override
    public String toString() {
        return "Theater{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", Address='" + Address + '\'' +
                ", showList=" + showList +
                ", auditoriumList=" + auditoriumList +
                '}';
    }
}
