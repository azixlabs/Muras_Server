package com.murasai.dto;

public record ScheduleLessonDto(
        Long id,
        String start,
        String end,
        String subject,
        String room,
        String type,
        String accent
) {
}
