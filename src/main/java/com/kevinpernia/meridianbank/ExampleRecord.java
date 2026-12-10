package com.kevinpernia.meridianbank;

import java.time.LocalDateTime;

public record ExampleRecord(
        String message,
        LocalDateTime timestamp
) {
}
