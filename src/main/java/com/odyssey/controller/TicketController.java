package com.odyssey.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.odyssey.dto.TicketProcessingResponse;
import com.odyssey.dto.TicketRequestDto;
import com.odyssey.model.Ticket;
import com.odyssey.service.TicketServiceImpl;

@RestController
@RequestMapping("/api")
public class TicketController {

    private final TicketServiceImpl ticketServiceImpl;

    public TicketController(TicketServiceImpl ticketServiceImpl) {
        this.ticketServiceImpl = ticketServiceImpl;
    }

    @PostMapping("/bulkTickets")
    public ResponseEntity<TicketProcessingResponse> processTickets(
            @RequestBody List<TicketRequestDto> requests) {

        TicketProcessingResponse response =
                ticketServiceImpl.processTickets(requests);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    
    @GetMapping("/viewAllTickets")
    public List<Ticket> viewAllTickets(){
    	return ticketServiceImpl.viewAllTickets();
    }

}