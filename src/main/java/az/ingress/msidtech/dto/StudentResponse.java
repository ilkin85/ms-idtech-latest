package az.ingress.msidtech.dto;

import az.ingress.msidtech.entity.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record StudentResponse(
        Long id,
        String name,
        String surName,
        String email,
        LocalDate birthDate,
        Status status,
        LocalDateTime createdDate
) {
}