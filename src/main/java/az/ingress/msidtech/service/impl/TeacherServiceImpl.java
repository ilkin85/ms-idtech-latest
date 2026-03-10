package az.ingress.msidtech.service.impl;

import az.ingress.msidtech.dto.TeacherRequest;
import az.ingress.msidtech.dto.TeacherResponse;
import az.ingress.msidtech.entity.Status;
import az.ingress.msidtech.entity.Teacher;
import az.ingress.msidtech.exception.CustomException;
import az.ingress.msidtech.mapper.TeacherMapper;
import az.ingress.msidtech.repository.TeacherRepository;
import az.ingress.msidtech.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    @Override
    @Transactional
    public TeacherResponse createTeacher(TeacherRequest request) {
        Teacher teacher = teacherMapper.toEntity(request);
        teacher.setStatus(Status.ACTIVE);
        return teacherMapper.toResponse(teacherRepository.save(teacher));
    }

    public List<Teacher> findByBirthDate(LocalDate date) {
        return teacherRepository.findAllByBirthDate(date);
    }

    @Override
    @Transactional(readOnly = true)
    public TeacherResponse getTeacher(Long id) {
        Teacher teacher = teacherRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Teacher not found"));

        if(teacher.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Teacher not active");
        }

        return teacherMapper.toResponse(teacher);
    }

    @Override
    @Transactional
    public TeacherResponse updateTeacher(Long id, TeacherRequest request) {
        Teacher teacher = teacherRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Teacher not found"));

        if(teacher.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Teacher not active");
        }

        teacher.setName(request.name());
        teacher.setSurName(request.surName());
        teacher.setEmail(request.email());
        teacher.setBirthDate(request.birthDate());

        return teacherMapper.toResponse(teacherRepository.save(teacher));
    }

    @Override
    @Transactional
    public void deleteTeacher(Long id) {
        Teacher teacher = teacherRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Teacher not found"));

        if(teacher.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Teacher already inactive");
        }

        if(!teacher.getCourses().isEmpty()) {
            throw new CustomException.BusinessRuleException("Cannot delete teacher with active courses");
        }

        teacher.setStatus(Status.INACTIVE);
        teacherRepository.save(teacher);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeacherResponse> getAllTeachers() {
        return teacherRepository.findAll()
                .stream()
                .filter(t -> t.getStatus() == Status.ACTIVE)
                .map(teacherMapper::toResponse)
                .toList();
    }
}