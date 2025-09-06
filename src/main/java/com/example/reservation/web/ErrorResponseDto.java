package com.example.reservation.web;


import java.time.LocalDate;

public record ErrorResponseDto (
        String message,
        String detailedMessage, // error message
        LocalDate errorTime

){
}
