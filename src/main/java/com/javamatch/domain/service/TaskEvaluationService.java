package com.javamatch.domain.service;

import com.javamatch.domain.model.Task;

public final class TaskEvaluationService {

    public boolean isCorrect(Task task, String answer) {
        if (task == null) {
            return false;
        }
        String expected = normalize(task.getExpectedAnswer());
        String actual = normalize(answer);
        return expected.equalsIgnoreCase(actual);
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim();
    }
}
