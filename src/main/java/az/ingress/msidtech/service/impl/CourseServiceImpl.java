package az.ingress.msidtech.service.impl;

import az.ingress.msidtech.dto.CourseRequest;
import az.ingress.msidtech.dto.CourseResponse;
import az.ingress.msidtech.entity.Course;
import az.ingress.msidtech.entity.Status;
import az.ingress.msidtech.entity.Teacher;
import az.ingress.msidtech.exception.CustomException;
import az.ingress.msidtech.mapper.CourseMapper;
import az.ingress.msidtech.repository.CourseRepository;
import az.ingress.msidtech.repository.TeacherRepository;
import az.ingress.msidtech.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;




@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final CourseMapper courseMapper;

    @Override
    @Transactional
    public CourseResponse createCourse(CourseRequest request) {
        Teacher teacher = teacherRepository.findDetailedById(request.teacherId())
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Teacher not found"));

        if (teacher.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Teacher not active");
        }

        Course course = courseMapper.toEntity(request);
        course.setTeacher(teacher);
        course.setStatus(Status.ACTIVE);

        return courseMapper.toResponse(courseRepository.save(course));
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse getCourse(Long id) {
        Course course = courseRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Course not found"));

        if (course.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Course not active");
        }

        return courseMapper.toResponse(course);
    }

    @Override
    @Transactional
    public CourseResponse updateCourse(Long id, CourseRequest request) {
        Course course = courseRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Course not found"));

        if (course.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Course not active");
        }

        if (request.title() != null) course.setTitle(request.title());
        if (request.description() != null) course.setDescription(request.description());
        if (request.price() != null) course.setPrice(request.price());
        if (request.status() != null) course.setStatus(request.status());

        if (request.teacherId() != null) {
            Teacher teacher = teacherRepository.findDetailedById(request.teacherId())
                    .orElseThrow(() -> new CustomException.ResourceNotFoundException("Teacher not found"));
            if (teacher.getStatus() != Status.ACTIVE) {
                throw new CustomException.ResourceNotFoundException("Teacher not active");
            }
            course.setTeacher(teacher);
        }

        return courseMapper.toResponse(courseRepository.save(course));
    }

    @Override
    @Transactional
    public void deleteCourse(Long id) {
        Course course = courseRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Course not found"));

        if (course.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Course already inactive");
        }

        if (!course.getEnrollments().isEmpty()) {
            throw new CustomException.BusinessRuleException("Cannot delete course with enrolled students");
        }

        course.setStatus(Status.INACTIVE);
        courseRepository.save(course);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .filter(c -> c.getStatus() == Status.ACTIVE)
                .map(courseMapper::toResponse)
                .toList();
    }
}