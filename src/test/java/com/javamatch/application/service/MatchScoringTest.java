package com.javamatch.application.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.javamatch.domain.enums.Difficulty;
import com.javamatch.domain.enums.Level;
import com.javamatch.domain.enums.Skill;
import com.javamatch.domain.model.Profile;
import com.javamatch.domain.model.Task;
import com.javamatch.domain.model.TaskAttempt;
import com.javamatch.domain.model.User;
import com.javamatch.infrastructure.repo.InMemoryAttemptRepository;
import com.javamatch.infrastructure.repo.InMemoryProfileRepository;
import com.javamatch.infrastructure.repo.InMemoryTaskRepository;
import com.javamatch.infrastructure.repo.InMemoryUserRepository;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class MatchScoringTest {

    @Test
    void topMatchesForMe_appliesBonusMath_andClampsTotal() {
        UUID meId = UUID.fromString("00000000-0000-0000-0000-000000000001");
        UUID candidateId = UUID.fromString(
            "00000000-0000-0000-0000-000000000002"
        );

        InMemoryUserRepository userRepository = new InMemoryUserRepository();
        InMemoryProfileRepository profileRepository =
            new InMemoryProfileRepository();
        InMemoryTaskRepository taskRepository = new InMemoryTaskRepository();
        InMemoryAttemptRepository attemptRepository =
            new InMemoryAttemptRepository();

        userRepository.save(new User(meId, "me@javamatch.dev"));
        userRepository.save(new User(candidateId, "candidate@javamatch.dev"));

        profileRepository.save(
            new Profile(
                meId,
                "Me",
                "",
                "UTC",
                "",
                3,
                Level.MIDDLE,
                Set.of(Skill.STREAMS, Skill.SQL)
            )
        );
        profileRepository.save(
            new Profile(
                candidateId,
                "Candidate",
                "",
                "UTC",
                "",
                5,
                Level.SENIOR,
                Set.of(Skill.STREAMS)
            )
        );

        taskRepository.save(
            new Task(
                1L,
                "Streams easy",
                Skill.STREAMS,
                Difficulty.EASY,
                "q",
                "x"
            )
        );

        attemptRepository.addAttempt(new TaskAttempt(meId, 1L, "x", true, 15));
        attemptRepository.addAttempt(new TaskAttempt(meId, 1L, "x", true, 15));
        attemptRepository.addAttempt(
            new TaskAttempt(candidateId, 1L, "x", true, 5)
        );
        attemptRepository.addAttempt(
            new TaskAttempt(candidateId, 1L, "x", true, 5)
        );

        ProgressAppService progressAppService = new ProgressAppService(
            attemptRepository,
            taskRepository
        );
        MatchAppService matchAppService = new MatchAppService(
            userRepository,
            profileRepository,
            taskRepository,
            attemptRepository,
            progressAppService
        );

        List<MatchView> matches = matchAppService.topMatchesForMe();

        assertEquals(1, matches.size());
        MatchView match = matches.get(0);

        assertEquals(100, match.baseSkillScore());
        assertEquals(3, match.interestBonus());
        assertEquals(5, match.levelBonus());
        assertEquals(100, match.score());
        assertTrue(match.explanation().contains("Skills"));
        assertTrue(match.explanation().contains("Interests"));
        assertTrue(match.explanation().contains("Level"));
        assertFalse(match.topCommonSkills().isEmpty());
    }
}
