package az.ingress.msidtech.dto;


import az.ingress.msidtech.entity.Status;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record StudentRequest(

        @NotBlank
        String name,

        @NotBlank
        String surName,

        @Email
        @NotBlank
        String email,

        @Past
        LocalDate birthDate,

        @NotNull
        Status status
) {}
