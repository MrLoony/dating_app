package com.javamatch.infrastructure.repo;

import com.javamatch.domain.model.Task;

import java.util.Map;

public interface TaskRepository extends Repository<Long, Task> {

    Map<Long, Task> asMap();
}
