package com.javamatch.infrastructure.seed;

import com.javamatch.domain.model.Profile;
import com.javamatch.domain.model.Task;
import com.javamatch.domain.model.TaskAttempt;
import com.javamatch.domain.model.User;
import com.javamatch.infrastructure.repo.AttemptRepository;
import com.javamatch.infrastructure.repo.ProfileRepository;
import com.javamatch.infrastructure.repo.TaskRepository;
import com.javamatch.infrastructure.repo.UserRepository;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class DataSeeder {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final TaskRepository taskRepository;
    private final AttemptRepository attemptRepository;

    public DataSeeder(UserRepository userRepository,
                      ProfileRepository profileRepository,
                      TaskRepository taskRepository,
                      AttemptRepository attemptRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.taskRepository = taskRepository;
        this.attemptRepository = attemptRepository;
    }

    public void seedIfEmpty() {
        if (!userRepository.findAll().isEmpty()) {
            return;
        }

        List<User> users = DemoData.users();
        List<Profile> profiles = DemoData.profiles();
        List<Task> tasks = DemoData.tasks();
        Map<UUID, List<TaskAttempt>> attemptsByUser = DemoData.attemptsByUser();

        users.forEach(userRepository::save);
        profiles.forEach(profileRepository::save);
        tasks.forEach(taskRepository::save);
        attemptsByUser.values().forEach(attempts -> attempts.forEach(attemptRepository::addAttempt));
    }
}
