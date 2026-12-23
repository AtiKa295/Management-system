package com.example.lms.dto;

import com.example.lms.entity.Teacher;
import org.mapstruct.MappingTarget;

public record UpdateTeacherRequest(String firstName, String lastName) {
}
