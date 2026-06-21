package com.murasai.dto;

public record UserProfileDto(
        String userName,
        String avatarBg,
        String email,
        String aiRatingKey,
        String aiGrade
) {
}
