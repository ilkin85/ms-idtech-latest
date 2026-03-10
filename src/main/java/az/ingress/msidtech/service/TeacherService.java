package az.ingress.msidtech.service;

import az.ingress.msidtech.dto.TeacherRequest;
import az.ingress.msidtech.dto.TeacherResponse;
import az.ingress.msidtech.entity.Teacher;

import java.time.LocalDate;
import java.util.List;

public interface TeacherService {
    TeacherResponse createTeacher(TeacherRequest request);
    TeacherResponse getTeacher(Long id);
    TeacherResponse updateTeacher(Long id, TeacherRequest request);
    void deleteTeacher(Long id); // soft delete
    List<TeacherResponse> getAllTeachers();
    List<Teacher> findByBirthDate(LocalDate date);
}