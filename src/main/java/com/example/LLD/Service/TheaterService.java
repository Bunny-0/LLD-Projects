package com.example.LLD.Service;

import com.example.LLD.Entity.*;
import com.example.LLD.Exception.AuditoriumNotFound;
import com.example.LLD.Exception.CityNotFoundException;
import com.example.LLD.Exception.TheaterNotFoundException;
import com.example.LLD.Repository.AuditoriumRepository;
import com.example.LLD.Repository.CityRepository;
import com.example.LLD.Repository.SeatRepository;
import com.example.LLD.Repository.TheaterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Service
public class TheaterService {

    TheaterRepository theaterRepository;
    CityRepository cityRepository;
    SeatRepository SeatRepository;

    AuditoriumRepository auditoriumRepository;;

    public TheaterService(TheaterRepository theaterRepository, CityRepository cityRepository,AuditoriumRepository auditoriumRepository,SeatRepository SeatRepository){
        this.theaterRepository = theaterRepository;
        this.cityRepository = cityRepository;
        this.auditoriumRepository= auditoriumRepository;
        this.SeatRepository=SeatRepository;
    }

    @Transactional
    public Theater createTheater(String name, String address, int cityId) throws CityNotFoundException {


        Theater theater = new Theater();
        theater.setName(name);
        theater.setAddress(address);

        Optional<City> city = cityRepository.findById(cityId);
        if (city.isEmpty()) {

            throw new CityNotFoundException("City with id " + cityId + " not found.");
        }
        // theater.setCity(city.get());
        City data = city.get();

        List<Theater> ll = data.getTheaters();
        ll.add(theater);
        theaterRepository.save(theater);
        cityRepository.save(data);

        return theater;
    }

    public Theater createAuditorium(int theaterId,String name, int capacity) throws TheaterNotFoundException {
        Optional<Theater> theaterOptional=theaterRepository.findById(theaterId);
        if(theaterOptional.isEmpty()){
            throw new TheaterNotFoundException("Theater with id "+theaterId+" not found.");
        }
        Theater theater=theaterOptional.get();

        Auditorium auditorium=new Auditorium();
        auditorium.setName(name);
        auditorium.setCapacity(capacity);
        auditoriumRepository.save(auditorium);
        theater.getAuditoriumList().add(auditorium);
        Theater theater1=theaterRepository.save(theater);
        return theater1;
    }

    public void addSeat(Map<SeatType,Integer> seatTypeIntegerMap, int auditoriumId) throws AuditoriumNotFound {

        Auditorium auditorium=auditoriumRepository.findById(auditoriumId).get();
        if(auditorium==null){
            throw new AuditoriumNotFound("Auditorium with id "+auditoriumId+" not found.");
        }

        List<Seat> seatList=new ArrayList<>();
        for(SeatType seatType:seatTypeIntegerMap.keySet()){

            for(int i=0;i<seatTypeIntegerMap.get(seatType);i++){

                Seat seat=new Seat();
                seat.setSeatNumber(i+100);
                seat.setSeatType(seatType);

                seatList.add(seat);
            }
        }
        SeatRepository.saveAll(seatList);
        auditorium.setSeats(seatList);
        auditoriumRepository.save(auditorium);



    }
}
