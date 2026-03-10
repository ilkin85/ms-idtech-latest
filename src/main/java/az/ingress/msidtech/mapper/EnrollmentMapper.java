package az.ingress.msidtech.mapper;

import az.ingress.msidtech.dto.EnrollResponse;
import az.ingress.msidtech.entity.Enrollment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EnrollmentMapper {

    @Mapping(source = "student.id", target = "studentId")
    @Mapping(source = "course.id", target = "courseId")
    @Mapping(source = "id", target = "enrollmentId")
    EnrollResponse toResponse(Enrollment enrollment);
}