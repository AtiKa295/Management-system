package com.example.lms.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateGroupRequest(@NotBlank String groupName) {
}
