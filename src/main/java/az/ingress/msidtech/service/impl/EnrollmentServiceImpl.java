package az.ingress.msidtech.service.impl;

import az.ingress.msidtech.client.PaymentClient;
import az.ingress.msidtech.dto.EnrollRequest;
import az.ingress.msidtech.dto.EnrollResponse;
import az.ingress.msidtech.dto.PaymentRequest;
import az.ingress.msidtech.dto.PaymentResponse;
import az.ingress.msidtech.entity.*;
import az.ingress.msidtech.exception.CustomException;
import az.ingress.msidtech.mapper.EnrollmentMapper;
import az.ingress.msidtech.repository.CourseRepository;
import az.ingress.msidtech.repository.EnrollmentRepository;
import az.ingress.msidtech.repository.StudentRepository;
import az.ingress.msidtech.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentMapper enrollmentMapper;
    private final PaymentClient paymentClient;

    @Override
    @Transactional
    public EnrollResponse enrollStudent(EnrollRequest request) {

        if (enrollmentRepository.existsByStudentIdAndCourseId(request.studentId(), request.courseId())) {
            throw new CustomException.DuplicateResourceException("Student already enrolled in course");
        }

        Student student = studentRepository.findDetailedById(request.studentId())
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Student not found"));

        if (student.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Student not active");
        }

        Course course = courseRepository.findDetailedById(request.courseId())
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Course not found"));

        if (course.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Course not active");
        }

        PaymentRequest paymentRequest = new PaymentRequest(
                student.getId(),
                student.getName() + " " + student.getSurName(),
                student.getEmail(),
                course.getId(),
                request.cardNumber(),
                course.getPrice()
        );

        PaymentResponse paymentResponse = paymentClient.makePayment(paymentRequest);

        if (!paymentResponse.status().equals("SUCCESS")) {
            throw new RuntimeException("Payment failed");
        }



        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .status(Status.ACTIVE)
                .build();

        enrollmentRepository.save(enrollment);

        return enrollmentMapper.toResponse(enrollment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollResponse> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentDetailed(studentId)
                .stream()
                .filter(e -> e.getStudent().getStatus() == Status.ACTIVE &&
                        e.getCourse().getStatus() == Status.ACTIVE &&
                        e.getStatus() == Status.ACTIVE)
                .map(enrollmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollResponse> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseDetailed(courseId)
                .stream()
                .filter(e -> e.getStudent().getStatus() == Status.ACTIVE &&
                        e.getCourse().getStatus() == Status.ACTIVE &&
                        e.getStatus() == Status.ACTIVE)
                .map(enrollmentMapper::toResponse)
                .toList();
    }

    @Transactional
    @Override
    public void deleteEnrollment(Long enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Enrollment not found"));

        if (enrollment.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Enrollment already inactive");
        }

        enrollment.setStatus(Status.INACTIVE); // soft delete via enum
        enrollmentRepository.save(enrollment);
    }
}