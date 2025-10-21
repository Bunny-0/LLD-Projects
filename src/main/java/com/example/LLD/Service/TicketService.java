package com.example.LLD.Service;


import com.example.LLD.Entity.Ticket;
import com.example.LLD.Entity.TicketStatus;
import com.example.LLD.Entity.showSeat;
import com.example.LLD.Entity.showSeatState;
import com.example.LLD.Exception.SeatNotAvailableException;
import com.example.LLD.Repository.ShowRepository;
import com.example.LLD.Repository.ShowSeatRepository;
import com.example.LLD.Repository.TicketRepository;
import com.example.LLD.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TicketService {


    TicketRepository   ticketRepository;
    UserRepository userRepository;
    ShowRepository showRepository;

    ShowSeatRepository sh;

    @Autowired
    public TicketService(TicketRepository ticketRepository,ShowSeatRepository showSeatRepository,UserRepository userRepository,ShowRepository showRepository
    ){
        this.ticketRepository = ticketRepository;
        this.sh = showSeatRepository;
        this.userRepository = userRepository;
        this.showRepository = showRepository;
    }




    @Transactional(isolation = Isolation.SERIALIZABLE)


    public Ticket createTicket(int userId, int showId, List<Integer> showSeatsIds) throws SeatNotAvailableException{


      List<showSeat> showSeatRepositories = sh.findByIdIn(showSeatsIds);

      for(showSeat seat: showSeatRepositories){
         if(seat.getShowSeatState()!= showSeatState.AVAILABLE){
             throw new SeatNotAvailableException("Seat not available");
         }
      }

      for(showSeat seat: showSeatRepositories){
          seat.setShowSeatState(showSeatState.LOCKED);
          sh.save(seat);
      }

      Ticket ticket = new Ticket();

      ticket.setTicketStatus(TicketStatus.PENDING);
      ticket.setUser(userRepository.findById(userId).get());
      ticket.setShow(showRepository.findById(showId).get());
      ticket.setSeat(showSeatRepositories);
        Ticket res = ticketRepository.save(ticket);


return res;


    }
}
