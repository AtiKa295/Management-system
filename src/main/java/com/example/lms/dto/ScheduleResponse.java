package com.example.lms.dto;

import java.time.LocalDateTime;

public record ScheduleResponse(
        Long id,
        Long groupId,
        Long teacherId,
        Long courseId,
        LocalDateTime startTime,
        LocalDateTime endTime
) {
}