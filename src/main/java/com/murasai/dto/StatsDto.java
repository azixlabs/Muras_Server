package com.murasai.dto;

public record StatsDto(
        int avgScorePercent,
        String aiRatingKey,
        int testsCompleted,
        int learningHours,
        String aiGrade
) {
}
