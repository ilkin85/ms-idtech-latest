package az.ingress.msidtech.dto;

import java.time.LocalDateTime;

public record EnrollResponse(
        Long enrollmentId,
        Long studentId,
        Long courseId,
        LocalDateTime enrolledAt
) {}
