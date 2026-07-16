package com.odyssey.service;

import java.util.List;

import com.odyssey.dto.TicketProcessingResponse;
import com.odyssey.dto.TicketRequestDto;
import com.odyssey.model.Ticket;

public interface TicketService {

    TicketProcessingResponse processTickets(List<TicketRequestDto> requests);
    
    List<Ticket> viewAllTickets();

}