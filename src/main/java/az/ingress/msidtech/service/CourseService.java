package az.ingress.msidtech.service;

import az.ingress.msidtech.dto.CourseRequest;
import az.ingress.msidtech.dto.CourseResponse;

import java.util.List;

public interface CourseService {
    CourseResponse createCourse(CourseRequest request);
    CourseResponse getCourse(Long id);
    CourseResponse updateCourse(Long id, CourseRequest request);
    void deleteCourse(Long id); // soft delete
    List<CourseResponse> getAllCourses();
}
