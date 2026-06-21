package com.murasai.dto;

public record StudyPlanItemDto(String dayKey, String taskKey, boolean completed, int sortOrder) {
}
