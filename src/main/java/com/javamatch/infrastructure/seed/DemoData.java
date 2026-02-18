package com.javamatch.infrastructure.seed;

import com.javamatch.domain.enums.Difficulty;
import com.javamatch.domain.enums.Level;
import com.javamatch.domain.enums.Skill;
import com.javamatch.domain.model.Profile;
import com.javamatch.domain.model.Task;
import com.javamatch.domain.model.TaskAttempt;
import com.javamatch.domain.model.User;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class DemoData {

    public static final UUID ME_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    public static final UUID USER_2 = UUID.fromString("00000000-0000-0000-0000-000000000002");
    public static final UUID USER_3 = UUID.fromString("00000000-0000-0000-0000-000000000003");
    public static final UUID USER_4 = UUID.fromString("00000000-0000-0000-0000-000000000004");
    public static final UUID USER_5 = UUID.fromString("00000000-0000-0000-0000-000000000005");
    public static final UUID USER_6 = UUID.fromString("00000000-0000-0000-0000-000000000006");
    public static final UUID USER_7 = UUID.fromString("00000000-0000-0000-0000-000000000007");

    private DemoData() {
    }

    public static List<User> users() {
        return List.of(
                new User(ME_USER_ID, "me@javamatch.dev"),
                new User(USER_2, "alice@javamatch.dev"),
                new User(USER_3, "bob@javamatch.dev"),
                new User(USER_4, "carol@javamatch.dev"),
                new User(USER_5, "dave@javamatch.dev"),
                new User(USER_6, "erin@javamatch.dev"),
                new User(USER_7, "frank@javamatch.dev")
        );
    }

    public static List<Profile> profiles() {
        return List.of(
                new Profile(
                        ME_USER_ID,
                        "You",
                        "Remote",
                        "UTC",
                        "Exploring Java matching.",
                        3,
                        Level.MIDDLE,
                        Set.of(Skill.COLLECTIONS, Skill.STREAMS, Skill.OOP)
                ),
                new Profile(
                        USER_2,
                        "Alice",
                        "Berlin",
                        "Europe/Berlin",
                        "Enjoys fluent stream pipelines.",
                        4,
                        Level.MIDDLE,
                        Set.of(Skill.STREAMS, Skill.COLLECTIONS, Skill.SQL)
                ),
                new Profile(
                        USER_3,
                        "Bob",
                        "Warsaw",
                        "Europe/Warsaw",
                        "Collection performance nerd.",
                        5,
                        Level.MIDDLE,
                        Set.of(Skill.COLLECTIONS, Skill.STREAMS, Skill.SPRING)
                ),
                new Profile(
                        USER_4,
                        "Carol",
                        "Toronto",
                        "America/Toronto",
                        "Threads, locks, and clean object models.",
                        7,
                        Level.SENIOR,
                        Set.of(Skill.CONCURRENCY, Skill.OOP, Skill.SPRING)
                ),
                new Profile(
                        USER_5,
                        "Dave",
                        "Austin",
                        "America/Chicago",
                        "Concurrency-first backend engineer.",
                        6,
                        Level.SENIOR,
                        Set.of(Skill.CONCURRENCY, Skill.OOP, Skill.SQL)
                ),
                new Profile(
                        USER_6,
                        "Erin",
                        "Lisbon",
                        "Europe/Lisbon",
                        "Spring + SQL practitioner.",
                        2,
                        Level.JUNIOR,
                        Set.of(Skill.SPRING, Skill.SQL, Skill.COLLECTIONS)
                ),
                new Profile(
                        USER_7,
                        "Frank",
                        "Kyiv",
                        "Europe/Kyiv",
                        "Balanced full-stack Java habits.",
                        8,
                        Level.SENIOR,
                        Set.of(Skill.OOP, Skill.STREAMS, Skill.SPRING)
                )
        );
    }

    public static List<Task> tasks() {
        return List.of(
                new Task(1L, "Pick list impl", Skill.COLLECTIONS, Difficulty.EASY,
                        "Which list has fast random access?", "ArrayList"),
                new Task(2L, "Set complexity", Skill.COLLECTIONS, Difficulty.MEDIUM,
                        "Average lookup complexity in HashSet?", "O(1)"),
                new Task(3L, "Stream map", Skill.STREAMS, Difficulty.EASY,
                        "Operation for transforming each element?", "map"),
                new Task(4L, "Stream optional", Skill.STREAMS, Difficulty.MEDIUM,
                        "Result type of findFirst?", "Optional"),
                new Task(5L, "Encapsulation", Skill.OOP, Difficulty.EASY,
                        "OOP principle for hiding fields?", "encapsulation"),
                new Task(6L, "Polymorphism use", Skill.OOP, Difficulty.HARD,
                        "Core OOP feature enabling many forms?", "polymorphism"),
                new Task(7L, "Thread safety", Skill.CONCURRENCY, Difficulty.EASY,
                        "Keyword for intrinsic lock blocks?", "synchronized"),
                new Task(8L, "Concurrent map", Skill.CONCURRENCY, Difficulty.HARD,
                        "Thread-safe hash map class?", "ConcurrentHashMap"),
                new Task(9L, "Bean stereotype", Skill.SPRING, Difficulty.EASY,
                        "Annotation for service component?", "Service"),
                new Task(10L, "DI style", Skill.SPRING, Difficulty.MEDIUM,
                        "Preferred dependency injection style?", "constructor"),
                new Task(11L, "SQL join", Skill.SQL, Difficulty.EASY,
                        "Keyword to combine rows across tables?", "JOIN"),
                new Task(12L, "Grouped query", Skill.SQL, Difficulty.HARD,
                        "Clause used with aggregate filtering?", "HAVING")
        );
    }

    public static Map<UUID, List<TaskAttempt>> attemptsByUser() {
        Map<UUID, List<TaskAttempt>> attempts = new LinkedHashMap<>();

        attempts.put(USER_2, List.of(
                attempt(USER_2, 3L, "map", true),
                attempt(USER_2, 4L, "Optional", true),
                attempt(USER_2, 1L, "ArrayList", true),
                attempt(USER_2, 2L, "O(1)", true),
                attempt(USER_2, 9L, "Component", false)
        ));

        attempts.put(USER_3, List.of(
                attempt(USER_3, 1L, "ArrayList", true),
                attempt(USER_3, 2L, "O(1)", true),
                attempt(USER_3, 3L, "map", true),
                attempt(USER_3, 4L, "Optional", true),
                attempt(USER_3, 11L, "INNER", false),
                attempt(USER_3, 10L, "setter", false)
        ));

        attempts.put(USER_4, List.of(
                attempt(USER_4, 7L, "synchronized", true),
                attempt(USER_4, 8L, "ConcurrentHashMap", true),
                attempt(USER_4, 5L, "encapsulation", true),
                attempt(USER_4, 6L, "polymorphism", true),
                attempt(USER_4, 4L, "Optional", true),
                attempt(USER_4, 2L, "O(n)", false)
        ));

        attempts.put(USER_5, List.of(
                attempt(USER_5, 7L, "synchronized", true),
                attempt(USER_5, 8L, "ConcurrentHashMap", true),
                attempt(USER_5, 6L, "polymorphism", true),
                attempt(USER_5, 5L, "inheritance", false),
                attempt(USER_5, 11L, "JOIN", true),
                attempt(USER_5, 12L, "HAVING", true),
                attempt(USER_5, 9L, "Repository", false)
        ));

        attempts.put(USER_6, List.of(
                attempt(USER_6, 9L, "Service", true),
                attempt(USER_6, 10L, "constructor", true),
                attempt(USER_6, 11L, "JOIN", true),
                attempt(USER_6, 12L, "WHERE", false),
                attempt(USER_6, 1L, "LinkedList", false)
        ));

        attempts.put(USER_7, List.of(
                attempt(USER_7, 5L, "encapsulation", true),
                attempt(USER_7, 6L, "polymorphism", true),
                attempt(USER_7, 3L, "map", true),
                attempt(USER_7, 9L, "Service", true),
                attempt(USER_7, 10L, "constructor", true),
                attempt(USER_7, 7L, "volatile", false)
        ));

        return Map.copyOf(attempts);
    }

    private static TaskAttempt attempt(UUID userId, long taskId, String submittedAnswer, boolean correct) {
        return new TaskAttempt(userId, taskId, submittedAnswer, correct, correct ? 1 : 0);
    }
}
