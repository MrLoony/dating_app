package com.javamatch.application.service;

import com.javamatch.domain.enums.Skill;
import java.util.Set;
import java.util.UUID;

public record MatchView(
    UUID userId,
    String displayName,
    int score,
    int baseSkillScore,
    int interestBonus,
    int levelBonus,
    String explanation,
    Set<Skill> topCommonSkills
) {}
