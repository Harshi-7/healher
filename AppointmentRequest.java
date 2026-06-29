package com.healher.api.appointment;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull Long userId,
        @NotNull Long doctorId,
        @NotNull @Future LocalDateTime appointmentTime,
        @NotBlank @Size(max = 1000) String reason
) {
}
