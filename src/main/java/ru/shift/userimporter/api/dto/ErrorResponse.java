package ru.shift.userimporter.api.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        int statusCode,
        LocalDateTime time,
        String massage
) {
}
