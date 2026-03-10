package az.ingress.msidtech.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TeacherResponse(
        Long id,
        String name,
        String surName,
        String email,
        LocalDate birthDate,
        LocalDateTime createdDate
) {}