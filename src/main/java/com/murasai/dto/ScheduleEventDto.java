package com.murasai.dto;

public record ScheduleEventDto(
        Long id,
        String titleKey,
        int eventDay,
        int eventMonth,
        String icon,
        String color
) {
}
