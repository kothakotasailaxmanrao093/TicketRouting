package com.odyssey.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.odyssey.assistant.AiAssistant;
import com.odyssey.dto.GptResponseDto;
import com.odyssey.dto.TicketProcessingResponse;
import com.odyssey.dto.TicketRequestDto;
import com.odyssey.dto.TicketResponseDto;
import com.odyssey.model.Ticket;
import com.odyssey.repository.TicketRepository;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository repository;
    private final AiAssistant assistant;

    public TicketServiceImpl(TicketRepository repository,
                             AiAssistant assistant) {
        this.repository = repository;
        this.assistant = assistant;
    }

    @Override
    public TicketProcessingResponse processTickets(List<TicketRequestDto> requests) {

        List<TicketResponseDto> validTickets = new ArrayList<>();
        List<TicketResponseDto> partialValidTickets = new ArrayList<>();
        List<TicketResponseDto> invalidTickets = new ArrayList<>();

        for (TicketRequestDto request : requests) {

            // STEP 1 : Ticket Validation
            if (isTicketMissing(request)) {

                invalidTickets.add(buildInvalidResponse(
                        request,
                        List.of("Ticket cannot be null or empty.")
                ));

                continue;
            }

            // STEP 2 : Validate Name & Email
            List<String> validationErrors = validateRequest(request);

            // STEP 3 : GPT Call
            GptResponseDto aiResponse = assistant.chat(request.ticket());

            // STEP 4 : Valid Ticket
            if (validationErrors.isEmpty()) {

                Ticket savedTicket = saveTicket(request, aiResponse);

                validTickets.add(buildResponse(
                        savedTicket,
                        validationErrors
                ));

            }

            // STEP 5 : Partial Valid Ticket
            else {

                partialValidTickets.add(buildPartialResponse(
                        request,
                        aiResponse,
                        validationErrors
                ));

            }

        }

        return new TicketProcessingResponse(
                validTickets,
                partialValidTickets,
                invalidTickets
        );
    }

    // ======================================================
    // VALIDATIONS
    // ======================================================

    private boolean isTicketMissing(TicketRequestDto request) {

        return request.ticket() == null ||
               request.ticket().trim().isEmpty();

    }

    private List<String> validateRequest(TicketRequestDto request) {

        List<String> errors = new ArrayList<>();

        // Full Name

        if (request.fullName() == null ||
                request.fullName().trim().isEmpty()) {

            errors.add("Full Name is required.");

        }

        // Email

        if (request.email() == null ||
                request.email().trim().isEmpty()) {

            errors.add("Email is required.");

        } else if (!request.email().matches("^[A-Za-z0-9+_.-]+@gmail\\.com$")) {

            errors.add("Email must end with @gmail.com");

        }

        return errors;

    }

    // ======================================================
    // DATABASE SAVE
    // ======================================================

    private Ticket saveTicket(TicketRequestDto request,
                              GptResponseDto ai) {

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

        return repository.save(ticket);

    }

    // ======================================================
    // BUILD VALID RESPONSE
    // ======================================================

    private TicketResponseDto buildResponse(Ticket ticket,
                                            List<String> errors) {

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

    // ======================================================
    // BUILD PARTIAL RESPONSE
    // ======================================================

    private TicketResponseDto buildPartialResponse(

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

    // ======================================================
    // BUILD INVALID RESPONSE
    // ======================================================

    private TicketResponseDto buildInvalidResponse(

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