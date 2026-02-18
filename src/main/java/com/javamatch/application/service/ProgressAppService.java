package com.javamatch.application.service;

import com.javamatch.domain.model.SkillVector;
import com.javamatch.infrastructure.repo.AttemptRepository;
import com.javamatch.infrastructure.repo.TaskRepository;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ProgressAppService {

    public static final UUID ME_USER_ID = UUID.fromString(
        "00000000-0000-0000-0000-000000000001"
    );
    public static final int SENIOR_POOL_UNLOCK_SCORE = 25;

    private final AttemptRepository attemptRepository;
    private final TaskRepository taskRepository;

    public ProgressAppService(
        AttemptRepository attemptRepository,
        TaskRepository taskRepository
    ) {
        this.attemptRepository = attemptRepository;
        this.taskRepository = taskRepository;
    }

    public int myTotalScore() {
        return attemptRepository
            .findByUserId(ME_USER_ID)
            .stream()
            .mapToInt(attempt -> Math.max(0, attempt.getScoreDelta()))
            .sum();
    }

    public boolean isSeniorPoolUnlocked() {
        return myTotalScore() >= SENIOR_POOL_UNLOCK_SCORE;
    }

    public SkillVector mySkillVector() {
        return SkillVector.fromAttempts(
            attemptRepository.findByUserId(ME_USER_ID),
            taskRepository.asMap()
        );
    }
}
