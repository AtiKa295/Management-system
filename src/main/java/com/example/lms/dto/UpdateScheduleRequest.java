package com.example.lms.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record UpdateScheduleRequest(
        @NotNull Long groupId,
        Long teacherId,
        Long courseId,
        @NotNull LocalDateTime startTime,
        @NotNull LocalDateTime endTime
) {
}