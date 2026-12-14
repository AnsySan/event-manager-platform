package dev.sorokin.eventmanager.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ErrorMessageResponse(
        String message,
        String detailedMessage,
        LocalDateTime dateTime
) {
}
