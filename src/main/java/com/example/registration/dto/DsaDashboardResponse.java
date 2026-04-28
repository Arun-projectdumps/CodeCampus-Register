package com.example.registration.dto;

import java.util.List;
import java.util.Map;

public record DsaDashboardResponse(
        long totalStudents,
        int totalProblemsSolved,
        double averageProblemsSolved,
        String mostPopularTopic,
        Map<String, Long> topicDistribution,
        List<DsaLeaderboardEntry> topProblemSolvers
) {
}
