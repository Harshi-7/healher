package com.healher.api.user;

import java.time.Instant;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        Integer age,
        String city,
        String community,
        String medicalConcern,
        Instant createdAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getAge(),
                user.getCity(),
                user.getCommunity(),
                user.getMedicalConcern(),
                user.getCreatedAt()
        );
    }
}
