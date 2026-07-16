package com.odyssey.mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.odyssey.dto.GptResponseDto;
import com.odyssey.dto.TicketRequestDto;
import com.odyssey.dto.TicketResponseDto;
import com.odyssey.model.Ticket;

@Component
public class TicketMapper {

    public Ticket toEntity(TicketRequestDto request, GptResponseDto ai) {

        Ticket ticket = new Ticket();

        ticket.setInternalTicketId(UUID.randomUUID().toString());
        ticket.setTicketId(request.ticketId());
        ticket.setFullName(request.fullName());
        ticket.setEmail(request.email());
        ticket.setTicket(request.ticket());

        ticket.setCategory(ai.category());
        ticket.setPriority(ai.priority());
        ticket.setAssignedTeam(ai.assignedTeam());
        ticket.setReason(ai.reason());
        ticket.setConfidence(ai.confidence());
        ticket.setCreatedAt(LocalDateTime.now());

        return ticket;
    }

    public TicketResponseDto toResponse(Ticket ticket, List<String> errors) {

        return new TicketResponseDto(
                ticket.getTicketId(),
                ticket.getFullName(),
                ticket.getEmail(),
                ticket.getTicket(),
                ticket.getCategory(),
                ticket.getPriority(),
                ticket.getAssignedTeam(),
                ticket.getReason(),
                ticket.getConfidence(),
                errors
        );
    }

    public TicketResponseDto toPartialResponse(
            TicketRequestDto request,
            GptResponseDto ai,
            List<String> errors) {

        return new TicketResponseDto(
                request.ticketId(),
                request.fullName(),
                request.email(),
                request.ticket(),
                ai.category(),
                ai.priority(),
                ai.assignedTeam(),
                ai.reason(),
                ai.confidence(),
                errors
        );
    }

    public TicketResponseDto toInvalidResponse(
            TicketRequestDto request,
            List<String> errors) {

        return new TicketResponseDto(
                request.ticketId(),
                request.fullName(),
                request.email(),
                request.ticket(),
                null,
                null,
                null,
                null,
                0.0,
                errors
        );
    }
}
