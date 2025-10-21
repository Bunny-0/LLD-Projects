package com.example.LLD.Service;

import com.example.LLD.Entity.Auditorium;
import com.example.LLD.Repository.AuditoriumRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class AuditoriumService {


    AuditoriumRepository auditoriumRepository;

    @Autowired
    public AuditoriumService(AuditoriumRepository auditoriumRepository){
        this.auditoriumRepository = auditoriumRepository;
    }


}
