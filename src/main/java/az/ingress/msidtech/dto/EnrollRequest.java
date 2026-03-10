package az.ingress.msidtech.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EnrollRequest(

        @NotNull
        Long studentId,

        @NotNull
        Long courseId,

        @NotBlank
        String cardNumber

) {}