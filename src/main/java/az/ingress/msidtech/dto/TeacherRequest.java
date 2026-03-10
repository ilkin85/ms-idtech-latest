package az.ingress.msidtech.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;


import java.time.LocalDate;

public record TeacherRequest(

        @NotBlank
        String name,

        @NotBlank
        String surName,

        @Email
        @NotBlank
        String email,

        @Past
        LocalDate birthDate
) {}