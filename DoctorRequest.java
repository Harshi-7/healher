package com.healher.api.doctor;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record DoctorRequest(
        @NotBlank @Size(max = 120) String fullName,
        @NotBlank @Email @Size(max = 160) String email,
        @NotBlank @Size(max = 20) String phone,
        @NotBlank @Size(max = 120) String specialization,
        @NotBlank @Size(max = 100) String city,
        @NotNull @DecimalMin("0.00") BigDecimal consultationFee,
        boolean freeConsultationAvailable,
        boolean available,
        @Size(max = 1000) String bio
) {
}
