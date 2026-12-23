package com.example.lms.mapper;

import com.example.lms.dto.CourseResponse;
import com.example.lms.dto.CreateCourseRequest;
import com.example.lms.dto.UpdateCourseRequest;
import com.example.lms.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    @Mapping(target = "teacher", ignore = true)
    Course toEntity(CreateCourseRequest request);

    @Mapping(target = "teacherId", source = "teacher.id")
    CourseResponse toResponse(Course course);

    List<CourseResponse> toResponses(List<Course> courses);

    @Mapping(target = "teacher", ignore = true)
    void updateCourse(UpdateCourseRequest request, @MappingTarget Course course);
}