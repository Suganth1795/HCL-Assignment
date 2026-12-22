package com.example.studentapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record StudentPatchRequest(
    @Schema(example = "Arjun K")
    @Size(min = 1, max = 100, message = "Name must be between 1 and 100 characters")
    String name,

    @Schema(example = "arjun.new@college.edu")
    @Email(message = "Email must be valid")
    String email,

    @Schema(example = "IT")
    @Size(min = 1, max = 50, message = "Department must be between 1 and 50 characters")
    String department,

    @Schema(example = "7")
    @Min(value = 1, message = "Semester must be at least 1")
    @Max(value = 8, message = "Semester must be at most 8")
    Integer semester,

    @Schema(example = "9.10")
    @DecimalMin(value = "0.0", message = "GPA cannot be negative")
    @DecimalMax(value = "10.0", message = "GPA cannot exceed 10.0")
    Double gpa
) {
}
