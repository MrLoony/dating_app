package com.javamatch.domain.enums;

public enum Difficulty {
    EASY(5),
    MEDIUM(10),
    HARD(20);

    private final int baseScore;

    Difficulty(int baseScore) {
        this.baseScore = baseScore;
    }

    public int baseScore() {
        return baseScore;
    }
}
