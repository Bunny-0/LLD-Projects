package com.example.LLD.controller;


import com.example.LLD.Entity.City;
import com.example.LLD.Service.cityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class cityController {

    cityService cityService;

    @Autowired
    public cityController(cityService cityService){
        this.cityService = cityService;
    }


    public City createCity(String name,int pinCode){

        City city=new City();
        city.setName(name);
        city.setPinCode(pinCode);
        City res=cityService.createCity(city);
        return res;
    }




}
