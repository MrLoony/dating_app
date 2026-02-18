package com.javamatch.domain.model;

import com.javamatch.domain.enums.Difficulty;
import com.javamatch.domain.enums.Skill;

public final class Task {

    private final long id;
    private final String title;
    private final Skill skill;
    private final Difficulty difficulty;
    private final String statement;
    private final String expectedAnswer;

    public Task(long id,
                String title,
                Skill skill,
                Difficulty difficulty,
                String statement,
                String expectedAnswer) {
        this.id = id;
        this.title = title;
        this.skill = skill;
        this.difficulty = difficulty;
        this.statement = statement;
        this.expectedAnswer = expectedAnswer;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Skill getSkill() {
        return skill;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getStatement() {
        return statement;
    }

    public String getExpectedAnswer() {
        return expectedAnswer;
    }
}
