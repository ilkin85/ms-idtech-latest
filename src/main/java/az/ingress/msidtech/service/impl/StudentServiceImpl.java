package az.ingress.msidtech.service.impl;

import az.ingress.msidtech.dto.StudentRequest;
import az.ingress.msidtech.dto.StudentResponse;
import az.ingress.msidtech.entity.Status;
import az.ingress.msidtech.entity.Student;
import az.ingress.msidtech.exception.CustomException;
import az.ingress.msidtech.mapper.StudentMapper;
import az.ingress.msidtech.repository.StudentRepository;
import az.ingress.msidtech.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    @Transactional
    public StudentResponse createStudent(StudentRequest request) {
        Student student = studentMapper.toEntity(request);
        student.setStatus(Status.ACTIVE);
        return studentMapper.toResponse(studentRepository.save(student));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudent(Long id) {
        Student student = studentRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Student not found"));

        if(student.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Student not active");
        }

        return studentMapper.toResponse(student);
    }

    @Override
    @Transactional
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = studentRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Student not found"));

        if(student.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Student not active");
        }

        student.setName(request.name());
        student.setSurName(request.surName());
        student.setEmail(request.email());
        student.setBirthDate(request.birthDate());
        student.setStatus(request.status());

        return studentMapper.toResponse(studentRepository.save(student));
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findDetailedById(id)
                .orElseThrow(() -> new CustomException.ResourceNotFoundException("Student not found"));

        if(student.getStatus() != Status.ACTIVE) {
            throw new CustomException.ResourceNotFoundException("Student already inactive");
        }

        student.setStatus(Status.INACTIVE); // soft delete with enum
        studentRepository.save(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .filter(s -> s.getStatus() == Status.ACTIVE)
                .map(studentMapper::toResponse)
                .toList();
    }
}