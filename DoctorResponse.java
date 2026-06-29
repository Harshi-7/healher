package com.healher.api.doctor;

import java.math.BigDecimal;
import java.time.Instant;

public record DoctorResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        String specialization,
        String city,
        BigDecimal consultationFee,
        boolean freeConsultationAvailable,
        boolean available,
        String bio,
        Instant createdAt
) {
    public static DoctorResponse from(Doctor doctor) {
        return new DoctorResponse(
                doctor.getId(),
                doctor.getFullName(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getSpecialization(),
                doctor.getCity(),
                doctor.getConsultationFee(),
                doctor.isFreeConsultationAvailable(),
                doctor.isAvailable(),
                doctor.getBio(),
                doctor.getCreatedAt()
        );
    }
}
