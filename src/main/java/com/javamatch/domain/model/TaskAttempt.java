package com.javamatch.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class TaskAttempt {

    private final UUID userId;
    private final long taskId;
    private final String submittedAnswer;
    private final boolean correct;
    private final int scoreDelta;
    private final Instant submittedAt;

    public TaskAttempt(UUID userId,
                       long taskId,
                       String submittedAnswer,
                       boolean correct,
                       int scoreDelta) {
        this.userId = Objects.requireNonNull(userId, "userId must not be null");
        if (taskId <= 0) {
            throw new IllegalArgumentException("taskId must be > 0");
        }

        this.taskId = taskId;
        this.submittedAnswer = submittedAnswer == null ? "" : submittedAnswer.trim();
        this.correct = correct;
        this.scoreDelta = scoreDelta;
        this.submittedAt = Instant.now();
    }

    public UUID getUserId() {
        return userId;
    }

    public long getTaskId() {
        return taskId;
    }

    public String getSubmittedAnswer() {
        return submittedAnswer;
    }

    public boolean isCorrect() {
        return correct;
    }

    public int getScoreDelta() {
        return scoreDelta;
    }

    public Instant getSubmittedAt() {
        return submittedAt;
    }
}
