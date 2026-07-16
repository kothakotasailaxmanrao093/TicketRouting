package com.odyssey.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.odyssey.assistant.AiAssistant;
import com.odyssey.dto.GptResponseDto;
import com.odyssey.dto.TicketProcessingResponse;
import com.odyssey.dto.TicketRequestDto;
import com.odyssey.dto.TicketResponseDto;
import com.odyssey.mapper.TicketMapper;
import com.odyssey.model.Ticket;
import com.odyssey.repository.TicketRepository;
import com.odyssey.validation.TicketValidator;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository repository;
    private final AiAssistant assistant;
    private final TicketValidator validator;
    private final TicketMapper mapper;

    public TicketServiceImpl(
            TicketRepository repository,
            AiAssistant assistant,
            TicketValidator validator,
            TicketMapper mapper) {

        this.repository = repository;
        this.assistant = assistant;
        this.validator = validator;
        this.mapper = mapper;
    }

    @Override
    public TicketProcessingResponse processTickets(List<TicketRequestDto> requests) {

        List<TicketResponseDto> validTickets = new ArrayList<>();
        List<TicketResponseDto> partialTickets = new ArrayList<>();
        List<TicketResponseDto> invalidTickets = new ArrayList<>();

        for (TicketRequestDto request : requests) {

            if (validator.isTicketMissing(request)) {
                invalidTickets.add(
                        mapper.toInvalidResponse(
                                request,
                                List.of("Ticket cannot be null or empty.")
                        )
                );
                continue;
            }

            List<String> errors = validator.validate(request);

            GptResponseDto ai = assistant.chat(request.ticket());

            if (errors.isEmpty()) {

                Ticket ticket = mapper.toEntity(request, ai);

                Ticket saved = repository.save(ticket);

                validTickets.add(
                        mapper.toResponse(saved, List.of())
                );

            } else {

                partialTickets.add(
                        mapper.toPartialResponse(request, ai, errors)
                );
            }
        }
        System.out.println("Valid Tickets   = "+validTickets.size());
        System.out.println("Partial Tickets = "+partialTickets.size());
        System.out.println("Invalid Tickets = "+invalidTickets.size());

        return new TicketProcessingResponse(validTickets, partialTickets, invalidTickets);
    }

	@Override
	public List<Ticket> viewAllTickets() {
		
		return repository.findAll();
	}
    
}