package com.odyssey.validation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.odyssey.dto.TicketRequestDto;

@Component
public class TicketValidator {

    public boolean isTicketMissing(TicketRequestDto request) {
        return request.ticket() == null || request.ticket().trim().isEmpty();
    }

    public List<String> validate(TicketRequestDto request) {

        List<String> errors = new ArrayList<>();

        if (request.fullName() == null || request.fullName().isBlank()) {
            errors.add("Full Name is required.");
        }

        if (request.email() == null || request.email().isBlank()) {
            errors.add("Email is required.");
        } else if (!request.email().matches("^[A-Za-z0-9+_.-]+@gmail\\.com$")) {
            errors.add("Email must end with @gmail.com");
        }

        return errors;
    }
}
