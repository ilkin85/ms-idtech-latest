package az.ingress.msidtech.dto;

import java.math.BigDecimal;

public record PaymentRequest(

        Long studentId,
        String studentName,
        String email,
        Long courseId,
        String cardNumber,
        BigDecimal amount
) {}
