package com.murasai.dto;

import java.util.List;

public record ScheduleDto(
        int dayOfWeek,
        List<ScheduleLessonDto> lessons,
        List<ScheduleEventDto> upcomingEvents,
        List<Integer> eventDays
) {
}
