package com.odyssey.service;

import java.util.List;

import com.odyssey.dto.TicketProcessingResponse;
import com.odyssey.dto.TicketRequestDto;

public interface TicketService {

    TicketProcessingResponse processTickets(List<TicketRequestDto> requests);

}