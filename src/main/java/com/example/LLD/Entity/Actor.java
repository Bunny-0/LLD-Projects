package com.example.LLD.Entity;

import jakarta.persistence.*;

import java.util.List;

@Entity

public class Actor {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
            int id;

    String name;

    @ManyToMany(mappedBy = "actors")
    List<Movie> movieList;
}
