package az.ingress.msidtech.service;

import az.ingress.msidtech.dto.StudentRequest;
import az.ingress.msidtech.dto.StudentResponse;

import java.util.List;

public interface StudentService {
    StudentResponse createStudent(StudentRequest request);
    StudentResponse getStudent(Long id);
    StudentResponse updateStudent(Long id, StudentRequest request);
    void deleteStudent(Long id); // soft delete
    List<StudentResponse> getAllStudents();
}