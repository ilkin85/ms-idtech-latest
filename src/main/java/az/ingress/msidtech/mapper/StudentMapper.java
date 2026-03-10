package az.ingress.msidtech.mapper;

import az.ingress.msidtech.dto.StudentRequest;
import az.ingress.msidtech.dto.StudentResponse;
import az.ingress.msidtech.entity.Student;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    Student toEntity(StudentRequest request);

    StudentResponse toResponse(Student entity);

    List<StudentResponse> toResponseList(List<Student> entities);
}