package com.javamatch.domain.service;

import com.javamatch.domain.model.SkillVector;
import com.javamatch.domain.model.User;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public final class MatchingAlgorithm {

    public List<MatchResult> rankMatches(UUID me,
                                         List<User> candidates,
                                         Map<UUID, SkillVector> vectors) {
        SkillVector myVector = vectors == null
                ? SkillVector.empty()
                : vectors.getOrDefault(me, SkillVector.empty());

        List<User> safeCandidates = candidates == null ? List.of() : candidates;
        Map<UUID, SkillVector> safeVectors = vectors == null ? Map.of() : vectors;

        return safeCandidates.stream()
                .filter(Objects::nonNull)
                .filter(user -> !user.getId().equals(me))
                .map(user -> {
                    SkillVector other = safeVectors.getOrDefault(user.getId(), SkillVector.empty());
                    int score = (int) Math.round(myVector.jaccardLike(other) * 100);
                    return new MatchResult(user, score);
                })
                .sorted(Comparator.comparingInt(MatchResult::score).reversed())
                .limit(10)
                .toList();
    }
}
