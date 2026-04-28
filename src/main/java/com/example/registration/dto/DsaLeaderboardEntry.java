package com.example.registration.dto;

import com.example.registration.model.DsaTopic;

public record DsaLeaderboardEntry(
        String name,
        String course,
        DsaTopic favoriteDsaTopic,
        int problemsSolved
) {
}
