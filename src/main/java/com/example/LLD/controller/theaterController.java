package com.example.LLD.controller;

import com.example.LLD.Entity.Theater;
import com.example.LLD.Exception.CityNotFoundException;
import com.example.LLD.Exception.TheaterNotFoundException;
import com.example.LLD.Service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class theaterController {

    TheaterService theaterService;

    @Autowired
    public theaterController(TheaterService theaterService){
        this.theaterService = theaterService;
    }


    public Theater createTheater(String name, String address,int cityId) throws CityNotFoundException {

        Theater res=theaterService.createTheater(name, address, cityId);
        return res;
    }

    public Theater createAuditorium(int theaterId,String name, int capacity) throws TheaterNotFoundException {
        Theater theater=theaterService.createAuditorium(theaterId, name, capacity);
        return theater;
    }


}
