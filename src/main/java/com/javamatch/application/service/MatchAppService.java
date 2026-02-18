package com.javamatch.application.service;

import com.javamatch.domain.enums.Level;
import com.javamatch.domain.enums.Skill;
import com.javamatch.domain.model.Profile;
import com.javamatch.domain.model.SkillVector;
import com.javamatch.domain.model.User;
import com.javamatch.infrastructure.repo.AttemptRepository;
import com.javamatch.infrastructure.repo.ProfileRepository;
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
import java.util.stream.Collectors;

@Service
public class MatchAppService {

    public static final UUID ME_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final TaskRepository taskRepository;
    private final AttemptRepository attemptRepository;
    private final ProgressAppService progressAppService;

    public MatchAppService(UserRepository userRepository,
                           ProfileRepository profileRepository,
                           TaskRepository taskRepository,
                           AttemptRepository attemptRepository,
                           ProgressAppService progressAppService) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.taskRepository = taskRepository;
        this.attemptRepository = attemptRepository;
        this.progressAppService = progressAppService;
    }

    public List<MatchView> topMatchesForMe() {
        List<User> users = userRepository.findAll();
        boolean seniorUnlocked = progressAppService.isSeniorPoolUnlocked();
        Map<Long, com.javamatch.domain.model.Task> tasksById = taskRepository.asMap();

        Map<UUID, SkillVector> vectors = users.stream()
                .collect(Collectors.toMap(
                        User::getId,
                        user -> SkillVector.fromAttempts(
                                attemptRepository.findByUserId(user.getId()),
                                tasksById
                        )
                ));

        Profile meProfile = profileRepository.findByUserId(ME_USER_ID)
                .orElseGet(() -> new Profile(
                        ME_USER_ID,
                        "You",
                        "",
                        "UTC",
                        "",
                        0,
                        Level.MIDDLE,
                        Set.of()
                ));
        SkillVector meVector = vectors.getOrDefault(ME_USER_ID, SkillVector.empty());

        return users.stream()
                .filter(user -> !ME_USER_ID.equals(user.getId()))
                .map(user -> buildCandidate(user, meProfile, meVector, vectors.getOrDefault(user.getId(), SkillVector.empty())))
                .filter(candidate -> seniorUnlocked || candidate.profile().getClaimedLevel() != Level.SENIOR)
                .sorted(Comparator.comparingInt((CandidateMatch c) -> c.view().score()).reversed())
                .limit(10)
                .map(CandidateMatch::view)
                .toList();
    }

    private CandidateMatch buildCandidate(User user,
                                          Profile meProfile,
                                          SkillVector meVector,
                                          SkillVector otherVector) {
        Profile otherProfile = profileRepository.findByUserId(user.getId())
                .orElseGet(() -> new Profile(
                        user.getId(),
                        user.getEmail(),
                        "",
                        "UTC",
                        "",
                        0,
                        Level.MIDDLE,
                        Set.of()
                ));

        int baseSkillScore = (int) Math.round(meVector.jaccardLike(otherVector) * 100);
        int interestBonus = interestBonus(meProfile.getInterests(), otherProfile.getInterests());
        int levelBonus = levelBonus(meProfile.getClaimedLevel(), otherProfile.getClaimedLevel());
        int totalScore = clamp(baseSkillScore + interestBonus + levelBonus, 0, 100);

        Set<Skill> topCommonSkills = topCommonSkills(meVector, otherVector);

        MatchView view = new MatchView(
                user.getId(),
                otherProfile.getDisplayName(),
                totalScore,
                baseSkillScore,
                interestBonus,
                levelBonus,
                explanation(baseSkillScore, interestBonus, levelBonus),
                topCommonSkills
        );
        return new CandidateMatch(otherProfile, view);
    }

    private int interestBonus(Set<Skill> mine, Set<Skill> theirs) {
        if (mine == null || mine.isEmpty() || theirs == null || theirs.isEmpty()) {
            return 0;
        }
        long shared = mine.stream().filter(theirs::contains).count();
        return Math.min(10, (int) shared * 3);
    }

    private int levelBonus(Level mine, Level theirs) {
        if (mine == null || theirs == null) {
            return 0;
        }
        int distance = Math.abs(mine.ordinal() - theirs.ordinal());
        if (distance == 0) {
            return 10;
        }
        if (distance == 1) {
            return 5;
        }
        return -5;
    }

    private String explanation(int baseSkillScore, int interestBonus, int levelBonus) {
        String levelPart = "Level " + signed(levelBonus);
        if (interestBonus == 0) {
            return "Skills " + baseSkillScore + " + " + levelPart;
        }
        return "Skills " + baseSkillScore + " + Interests " + interestBonus + " + " + levelPart;
    }

    private String signed(int value) {
        return value >= 0 ? "+" + value : String.valueOf(value);
    }

    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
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

    private record CandidateMatch(Profile profile, MatchView view) {
    }
}
