package com.example.LLD.Entity;


import jakarta.persistence.*;

import java.util.List;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String name;
    double ratings;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    List<Language> language;

    @ManyToMany
    List<Actor> actors;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    List<MovieFeature> features;



}
