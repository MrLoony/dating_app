package com.javamatch.infrastructure.repo;

import com.javamatch.domain.model.TaskAttempt;

import java.util.List;
import java.util.UUID;

public interface AttemptRepository {

    List<TaskAttempt> findByUserId(UUID userId);

    void addAttempt(TaskAttempt attempt);
}
