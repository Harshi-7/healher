package com.healher.api.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank @Size(max = 120) String fullName,
        @NotBlank @Email @Size(max = 160) String email,
        @NotBlank @Size(max = 20) String phone,
        @Min(1) @Max(120) Integer age,
        @NotBlank @Size(max = 100) String city,
        @Size(max = 160) String community,
        @Size(max = 1000) String medicalConcern
) {
}
