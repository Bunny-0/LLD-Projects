package com.example.LLD.Service;


import com.example.LLD.Entity.City;
import com.example.LLD.Repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class cityService {

    CityRepository cityRepository;

    @Autowired
    public cityService(CityRepository cityRepository){
        this.cityRepository = cityRepository;
    }
    public City createCity(City city){

        City res=cityRepository.save(city);
        return res;

    }
}
