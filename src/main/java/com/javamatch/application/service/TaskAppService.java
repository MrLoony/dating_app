package com.javamatch.application.service;

import com.javamatch.application.exception.NotFoundException;
import com.javamatch.domain.model.Task;
import com.javamatch.domain.model.TaskAttempt;
import com.javamatch.domain.service.TaskEvaluationService;
import com.javamatch.infrastructure.repo.AttemptRepository;
import com.javamatch.infrastructure.repo.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class TaskAppService {

    public static final UUID ME_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final TaskRepository taskRepository;
    private final AttemptRepository attemptRepository;
    private final TaskEvaluationService taskEvaluationService;

    public TaskAppService(TaskRepository taskRepository,
                          AttemptRepository attemptRepository,
                          TaskEvaluationService taskEvaluationService) {
        this.taskRepository = taskRepository;
        this.attemptRepository = attemptRepository;
        this.taskEvaluationService = taskEvaluationService;
    }

    public List<Task> listTasks() {
        return taskRepository.findAll();
    }

    public Task getTask(long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found id=" + id));
    }

    public AttemptResult submitMyAnswer(long taskId, String submittedAnswer) {
        Task task = getTask(taskId);
        boolean correct = taskEvaluationService.isCorrect(task, submittedAnswer);
        int scoreDelta = correct ? task.getDifficulty().baseScore() : 0;

        TaskAttempt attempt = new TaskAttempt(ME_USER_ID, taskId, submittedAnswer, correct, scoreDelta);
        attemptRepository.addAttempt(attempt);

        return new AttemptResult(
                correct,
                scoreDelta,
                submittedAnswer == null ? "" : submittedAnswer.trim(),
                task.getExpectedAnswer(),
                attempt.getSubmittedAt()
        );
    }

    public List<TaskAttempt> myRecentAttempts(int limit) {
        int safeLimit = Math.max(0, limit);
        return attemptRepository.findByUserId(ME_USER_ID).stream()
                .limit(safeLimit)
                .toList();
    }
}
