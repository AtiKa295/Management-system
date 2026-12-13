package com.example.lms.mapper;

import com.example.lms.dto.CreateTeacherRequest;
import com.example.lms.dto.TeacherResponse;
import com.example.lms.entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    Teacher toEntity(CreateTeacherRequest request);

    TeacherResponse toResponse(Teacher teacher);
}
