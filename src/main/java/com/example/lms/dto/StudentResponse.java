package com.example.lms.dto;

import java.util.Set;

public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        Set<Long> groupIds
) {
}