package com.javamatch.domain.model;

import com.javamatch.domain.enums.Difficulty;
import com.javamatch.domain.enums.Skill;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SkillVectorTest {

    @Test
    void fromAttempts_accumulatesCorrectOnly_andCapsAt100() {
        Task task1 = new Task(1L, "Streams hard", Skill.STREAMS, Difficulty.HARD, "q", "a");
        Task task2 = new Task(2L, "Streams medium", Skill.STREAMS, Difficulty.MEDIUM, "q", "a");
        Map<Long, Task> tasksById = Map.of(1L, task1, 2L, task2);

        UUID userId = UUID.randomUUID();
        List<TaskAttempt> attempts = new ArrayList<>();

        for (int i = 0; i < 6; i++) {
            attempts.add(new TaskAttempt(userId, 1L, "ok", true, 20));
        }
        attempts.add(new TaskAttempt(userId, 2L, "ok", true, 10));
        attempts.add(new TaskAttempt(userId, 1L, "wrong", false, 0));

        SkillVector vector = SkillVector.fromAttempts(attempts, tasksById);

        assertEquals(100, vector.getPoints().getOrDefault(Skill.STREAMS, 0));
        for (Skill skill : Skill.values()) {
            if (skill != Skill.STREAMS) {
                assertEquals(0, vector.getPoints().getOrDefault(skill, 0));
            }
        }
        assertEquals(0.0, vector.jaccardLike(SkillVector.empty()), 1e-9);
    }

    @Test
    void jaccardLike_basicSanity() {
        Task task = new Task(1L, "Streams easy", Skill.STREAMS, Difficulty.EASY, "q", "a");
        Map<Long, Task> tasksById = Map.of(1L, task);
        UUID userA = UUID.randomUUID();
        UUID userB = UUID.randomUUID();

        List<TaskAttempt> attemptsA = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            attemptsA.add(new TaskAttempt(userA, 1L, "ok", true, 5));
        }

        List<TaskAttempt> attemptsB = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            attemptsB.add(new TaskAttempt(userB, 1L, "ok", true, 5));
        }

        SkillVector v1 = SkillVector.fromAttempts(attemptsA, tasksById);
        SkillVector v2 = SkillVector.fromAttempts(attemptsB, tasksById);

        assertEquals(0.5, v1.jaccardLike(v2), 1e-9);
    }
}
