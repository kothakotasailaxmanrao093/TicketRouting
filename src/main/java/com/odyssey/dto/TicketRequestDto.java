package com.odyssey.dto;


public record TicketRequestDto(

        Integer ticketId,

        String fullName,

        String email,

        String ticket

) {

}
