package com.example.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateCourseRequest(
        @NotBlank String courseName,
        @NotBlank String courseDescription,
        @NotNull Long teacherId
) {
}