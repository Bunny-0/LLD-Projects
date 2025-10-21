package com.example.LLD.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name = "shows")
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    LocalDateTime startTime;
    LocalDateTime endTime;

    @OneToMany(mappedBy = "show",fetch = FetchType.EAGER)
    List<showSeat> showSeatList;

    @ManyToOne
    Auditorium auditorium;

    @OneToMany
    List<showSeatType> showSeatTypeList;


    @Enumerated(EnumType.STRING)
    Language language;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public List<showSeat> getShowSeatList() {
        return showSeatList;
    }

    public void setShowSeatList(List<showSeat> showSeatList) {
        this.showSeatList = showSeatList;
    }

    public Auditorium getAuditorium() {
        return auditorium;
    }

    public void setAuditorium(Auditorium auditorium) {
        this.auditorium = auditorium;
    }

    public List<showSeatType> getShowSeatTypeList() {
        return showSeatTypeList;
    }

    public void setShowSeatTypeList(List<showSeatType> showSeatTypeList) {
        this.showSeatTypeList = showSeatTypeList;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public List<showFeature> getShowFeatureList() {
        return showFeatureList;
    }

    public void setShowFeatureList(List<showFeature> showFeatureList) {
        this.showFeatureList = showFeatureList;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    @ElementCollection
    @Enumerated(EnumType.STRING)
    List<showFeature>   showFeatureList;

    @ManyToOne
    Movie movie;

}
