package az.ingress.msidtech.dto;



import az.ingress.msidtech.entity.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CourseRequest(
        @NotBlank
        String title,

        String description,

        @NotNull
        @Positive
        BigDecimal price,

        @NotNull
        Status status,

        @NotNull
        Long teacherId
) {}