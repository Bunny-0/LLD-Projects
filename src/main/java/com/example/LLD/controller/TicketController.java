package com.example.LLD.controller;

import com.example.LLD.Entity.Ticket;
import com.example.LLD.Exception.SeatNotAvailableException;
import com.example.LLD.Service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TicketController {

    TicketService ticketService;

    @Autowired
    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }

    public Ticket createTicket(int userId, int showId, List<Integer> showSeatsIds) throws SeatNotAvailableException {

        Ticket ticket= ticketService.createTicket(userId, showId, showSeatsIds);
        return ticket;
    }



}
