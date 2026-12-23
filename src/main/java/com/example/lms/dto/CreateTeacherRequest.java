package com.example.lms.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateTeacherRequest(
        @NotBlank String firstName,
        @NotBlank String lastName
) {
}
