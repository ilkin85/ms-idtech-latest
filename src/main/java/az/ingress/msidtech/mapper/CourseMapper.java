package az.ingress.msidtech.mapper;

import az.ingress.msidtech.dto.CourseRequest;
import az.ingress.msidtech.dto.CourseResponse;
import az.ingress.msidtech.entity.Course;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    Course toEntity(CourseRequest request);

    CourseResponse toResponse(Course entity);

    List<CourseResponse> toResponseList(List<Course> entities);
}