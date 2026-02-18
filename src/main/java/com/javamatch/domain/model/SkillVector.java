package com.javamatch.domain.model;

import com.javamatch.domain.enums.Skill;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class SkillVector {

    private static final int MAX_POINTS_PER_SKILL = 100;

    private final EnumMap<Skill, Integer> points;

    private SkillVector(EnumMap<Skill, Integer> points) {
        this.points = Objects.requireNonNull(points, "points must not be null");
    }

    public static SkillVector empty() {
        return new SkillVector(new EnumMap<>(Skill.class));
    }

    public static SkillVector fromAttempts(List<TaskAttempt> attempts, Map<Long, Task> tasksById) {
        EnumMap<Skill, Integer> computed = new EnumMap<>(Skill.class);
        List<TaskAttempt> safeAttempts = attempts == null ? List.of() : attempts;
        Map<Long, Task> safeTasks = tasksById == null ? Map.of() : tasksById;

        safeAttempts.stream()
                .filter(TaskAttempt::isCorrect)
                .map(attempt -> safeTasks.get(attempt.getTaskId()))
                .filter(Objects::nonNull)
                .filter(task -> task.getSkill() != null && task.getDifficulty() != null)
                .forEach(task -> computed.merge(
                        task.getSkill(),
                        task.getDifficulty().baseScore(),
                        (current, add) -> Math.min(MAX_POINTS_PER_SKILL, current + add)
                ));

        return new SkillVector(computed);
    }

    public double jaccardLike(SkillVector other) {
        if (other == null) {
            return 0.0;
        }

        int minSum = 0;
        int maxSum = 0;

        for (Skill skill : Skill.values()) {
            int a = points.getOrDefault(skill, 0);
            int b = other.points.getOrDefault(skill, 0);
            minSum += Math.min(a, b);
            maxSum += Math.max(a, b);
        }

        if (maxSum == 0) {
            return 0.0;
        }
        return (double) minSum / maxSum;
    }

    public Map<Skill, Integer> getPoints() {
        return Collections.unmodifiableMap(points);
    }
}
