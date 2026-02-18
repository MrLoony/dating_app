package com.javamatch.infrastructure.repo;

import com.javamatch.domain.model.Task;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryTaskRepository implements TaskRepository {

    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();

    @Override
    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public List<Task> findAll() {
        return tasks.values().stream()
                .sorted((a, b) -> Long.compare(a.getId(), b.getId()))
                .toList();
    }

    @Override
    public void save(Task entity) {
        if (entity == null) {
            return;
        }
        tasks.put(entity.getId(), entity);
    }

    @Override
    public Map<Long, Task> asMap() {
        return Collections.unmodifiableMap(Map.copyOf(tasks));
    }
}
