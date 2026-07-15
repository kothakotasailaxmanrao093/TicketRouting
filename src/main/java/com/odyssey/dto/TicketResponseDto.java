package com.odyssey.dto;

import java.util.List;

public record TicketResponseDto(

	    Integer ticketId,

	    String fullName,

	    String email,

	    String ticket,

	    String category,

	    String priority,

	    String assignedTeam,

	    String reason,

	    Double confidence,

	    List<String> validationErrors

	) {}