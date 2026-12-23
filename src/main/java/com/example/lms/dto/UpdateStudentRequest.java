package com.example.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

public record UpdateStudentRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotNull Set<Long> groupIds
) {
}