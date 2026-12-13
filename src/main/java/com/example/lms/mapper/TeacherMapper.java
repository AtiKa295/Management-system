package com.example.lms.mapper;

import com.example.lms.dto.CreateTeacherRequest;
import com.example.lms.dto.TeacherResponse;
import com.example.lms.dto.UpdateTeacherRequest;
import com.example.lms.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    Teacher toEntity(CreateTeacherRequest request);

    TeacherResponse toResponse(Teacher teacher);

    List<TeacherResponse> toResponses(List<Teacher> teachers);

    void updateTeacher(UpdateTeacherRequest request, @MappingTarget Teacher teacher);
}
