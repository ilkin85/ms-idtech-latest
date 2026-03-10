package az.ingress.msidtech.dto;


import az.ingress.msidtech.entity.Status;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CourseResponse(
        Long id,
        String title,
        String description,
        BigDecimal price,
        Status status,
        Long teacherId,
        LocalDateTime createdDate
) {}