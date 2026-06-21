package com.murasai.dto;

import jakarta.validation.constraints.NotBlank;

public record GenerateTestRequest(
        @NotBlank String topic,
        @NotBlank String difficulty
) {
}
