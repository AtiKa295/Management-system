package com.example.lms.dto;

public record CourseResponse(
        Long id,
        String courseName,
        String courseDescription,
        Long teacherId
) {
}