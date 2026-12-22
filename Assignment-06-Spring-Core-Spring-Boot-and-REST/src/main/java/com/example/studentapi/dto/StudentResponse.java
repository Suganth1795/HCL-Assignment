package com.example.studentapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record StudentResponse(
    @Schema(example = "1") Long id,
    @Schema(example = "Arjun Kumar") String name,
    @Schema(example = "arjun.kumar@college.edu") String email,
    @Schema(example = "CSE") String department,
    @Schema(example = "6") Integer semester,
    @Schema(example = "8.75") Double gpa
) {
}
