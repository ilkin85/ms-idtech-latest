package az.ingress.msidtech.service;

import az.ingress.msidtech.dto.EnrollRequest;
import az.ingress.msidtech.dto.EnrollResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface EnrollmentService {
    EnrollResponse enrollStudent(EnrollRequest request);
    List<EnrollResponse> getEnrollmentsByStudent(Long studentId);
    List<EnrollResponse> getEnrollmentsByCourse(Long courseId);

    @Transactional
    void deleteEnrollment(Long enrollmentId);
}
