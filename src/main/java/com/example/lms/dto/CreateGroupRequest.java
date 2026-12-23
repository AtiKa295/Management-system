package com.example.lms.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateGroupRequest(@NotBlank String groupName) {
}
