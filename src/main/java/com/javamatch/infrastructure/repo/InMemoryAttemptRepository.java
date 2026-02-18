package com.javamatch.infrastructure.repo;

import com.javamatch.domain.model.TaskAttempt;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class InMemoryAttemptRepository implements AttemptRepository {

    private final Map<UUID, List<TaskAttempt>> attemptsByUser = new ConcurrentHashMap<>();

    @Override
    public List<TaskAttempt> findByUserId(UUID userId) {
        return attemptsByUser.getOrDefault(userId, List.of()).stream()
                .sorted(Comparator.comparing(TaskAttempt::getSubmittedAt).reversed())
                .toList();
    }

    @Override
    public void addAttempt(TaskAttempt attempt) {
        if (attempt == null) {
            return;
        }
        attemptsByUser.computeIfAbsent(attempt.getUserId(), ignored -> new CopyOnWriteArrayList<>())
                .add(attempt);
    }
}
