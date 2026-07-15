package com.odyssey.dto;


public record GptResponseDto(

        String category,

        String priority,

        String assignedTeam,

        String reason,

        Double confidence

) {

}
