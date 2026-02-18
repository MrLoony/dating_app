package com.javamatch.application.service;

import java.time.Instant;

public record AttemptResult(
        boolean correct,
        int scoreDelta,
        String normalizedAnswer,
        String expectedAnswer,
        Instant submittedAt
) {
}
