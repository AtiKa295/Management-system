package com.example.lms.mapper;

import com.example.lms.dto.CreateStudentRequest;
import com.example.lms.dto.StudentResponse;
import com.example.lms.dto.UpdateStudentRequest;
import com.example.lms.entity.Group;
import com.example.lms.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    @Mapping(target = "groups", ignore = true)
    Student toEntity(CreateStudentRequest request);

    @Mapping(target = "groupId", source = "groups")
    StudentResponse toResponse(Student student);

    List<StudentResponse> toResponses(List<Student> students);

    @Mapping(target = "groups", ignore = true)
    void updateStudent(UpdateStudentRequest request, @MappingTarget Student student);

    default Set<Long> toGroupIds(Set<Group> groups) {
        return groups.stream()
                .map(Group::getId)
                .collect(Collectors.toSet());
    }
}