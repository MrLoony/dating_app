package com.javamatch.application.service;

import com.javamatch.domain.enums.Skill;
import com.javamatch.domain.model.SkillVector;
import com.javamatch.domain.model.User;
import com.javamatch.domain.service.MatchResult;
import com.javamatch.domain.service.MatchingAlgorithm;
import com.javamatch.infrastructure.repo.AttemptRepository;
import com.javamatch.infrastructure.repo.TaskRepository;
import com.javamatch.infrastructure.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class MatchAppService {

    public static final UUID ME_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final AttemptRepository attemptRepository;
    private final MatchingAlgorithm matchingAlgorithm;

    public MatchAppService(UserRepository userRepository,
                           TaskRepository taskRepository,
                           AttemptRepository attemptRepository,
                           MatchingAlgorithm matchingAlgorithm) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.attemptRepository = attemptRepository;
        this.matchingAlgorithm = matchingAlgorithm;
    }

    public List<MatchView> topMatchesForMe() {
        List<User> users = userRepository.findAll();
        Map<Long, com.javamatch.domain.model.Task> tasksById = taskRepository.asMap();

        Map<UUID, SkillVector> vectors = users.stream()
                .collect(Collectors.toMap(
                        User::getId,
                        user -> SkillVector.fromAttempts(
                                attemptRepository.findByUserId(user.getId()),
                                tasksById
                        )
                ));

        SkillVector meVector = vectors.getOrDefault(ME_USER_ID, SkillVector.empty());
        Map<UUID, User> usersById = users.stream().collect(Collectors.toMap(User::getId, Function.identity()));

        return matchingAlgorithm.rankMatches(ME_USER_ID, users, vectors).stream()
                .map(result -> toMatchView(result, usersById, vectors, meVector))
                .toList();
    }

    private MatchView toMatchView(MatchResult result,
                                  Map<UUID, User> usersById,
                                  Map<UUID, SkillVector> vectors,
                                  SkillVector meVector) {
        UUID userId = result.user().getId();
        User user = usersById.getOrDefault(userId, result.user());
        SkillVector otherVector = vectors.getOrDefault(userId, SkillVector.empty());

        Set<Skill> topCommonSkills = topCommonSkills(meVector, otherVector);

        return new MatchView(
                userId,
                user.getEmail(),
                result.score(),
                topCommonSkills
        );
    }

    private Set<Skill> topCommonSkills(SkillVector meVector, SkillVector otherVector) {
        EnumMap<Skill, Integer> overlap = new EnumMap<>(Skill.class);

        for (Skill skill : Skill.values()) {
            int mine = meVector.getPoints().getOrDefault(skill, 0);
            int theirs = otherVector.getPoints().getOrDefault(skill, 0);
            int common = Math.min(mine, theirs);
            if (common > 0) {
                overlap.put(skill, common);
            }
        }

        return overlap.entrySet().stream()
                .sorted(Map.Entry.<Skill, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(entry -> entry.getKey().name()))
                .limit(2)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }
}
