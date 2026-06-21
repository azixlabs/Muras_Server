package com.murasai.dto;

import java.util.List;

public record AnalyticsDto(
        StatsDto stats,
        List<ProgressPointDto> progress,
        List<SubjectScoreDto> subjects,
        List<SkillPointDto> skills
) {
}
