package com.murasai.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record ChatRequest(@NotEmpty List<@Valid ChatMessageDto> messages) {
}
