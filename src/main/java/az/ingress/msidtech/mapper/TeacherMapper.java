package az.ingress.msidtech.mapper;

import az.ingress.msidtech.dto.TeacherRequest;
import az.ingress.msidtech.dto.TeacherResponse;
import az.ingress.msidtech.entity.Teacher;
import org.mapstruct.Mapper;


import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    Teacher toEntity(TeacherRequest request);

    TeacherResponse toResponse(Teacher entity);

    List<TeacherResponse> toResponseList(List<Teacher> entities);
}

