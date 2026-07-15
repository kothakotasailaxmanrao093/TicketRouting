package com.odyssey.dto;

import java.util.List;

public record TicketProcessingResponse(

        List<TicketResponseDto> validTickets,

        List<TicketResponseDto> partialValidTickets,

        List<TicketResponseDto> invalidTickets

) {

}