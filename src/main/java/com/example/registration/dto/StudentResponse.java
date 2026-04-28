package com.example.registration.dto;

import com.example.registration.model.DsaTopic;
import com.example.registration.model.Gender;

import java.time.LocalDate;

public record StudentResponse(
        Long id,
        String name,
        LocalDate dob,
        Gender gender,
        String course,
        String email,
        DsaTopic favoriteDsaTopic,
        int problemsSolved
) {
}
