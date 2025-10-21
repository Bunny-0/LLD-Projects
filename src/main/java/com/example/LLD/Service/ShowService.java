package com.example.LLD.Service;


import com.example.LLD.Entity.*;
import com.example.LLD.Exception.AuditoriumNotFound;
import com.example.LLD.Repository.AuditoriumRepository;
import com.example.LLD.Repository.ShowRepository;
import com.example.LLD.Repository.ShowSeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ShowService {


    ShowRepository showRepository;
    AuditoriumRepository auditoriumRepository;
    ShowSeatRepository showSeatRepository;
    @Autowired
    public ShowService(ShowRepository showRepository,AuditoriumRepository auditoriumRepository,ShowSeatRepository showSeatRepository){
        this.showRepository = showRepository;
        this.auditoriumRepository = auditoriumRepository;
        this.showSeatRepository = showSeatRepository;
    }


    public void createShow(int movieId, int auditoriumId, LocalDateTime startTime, LocalDateTime endTime) throws AuditoriumNotFound {

        Show show=new Show();
        Auditorium auditorium=auditoriumRepository.findById(auditoriumId).get();
        if(auditorium==null){
            throw new AuditoriumNotFound("Auditorium not found");
        }

        show.setAuditorium(auditorium);
        show.setStartTime(startTime);
        show.setEndTime(endTime);
        Show data=showRepository.save(show);
        List<showSeat> showSeats=new ArrayList<>();
        for(Seat seat: auditorium.getSeats()){
            showSeat showSeat=new showSeat();
            showSeat.setSeat(seat);
            showSeat.setShow(show);
            showSeat.setShowSeatState(showSeatState.AVAILABLE);
            showSeats.add(showSeatRepository.save(showSeat));
        }

        data.setShowSeatList(showSeats);
        showRepository.save(data);


    }
}
