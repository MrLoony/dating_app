package com.javamatch.application.config;

import com.javamatch.domain.service.MatchingAlgorithm;
import com.javamatch.domain.service.TaskEvaluationService;
import com.javamatch.infrastructure.repo.AttemptRepository;
import com.javamatch.infrastructure.repo.InMemoryAttemptRepository;
import com.javamatch.infrastructure.repo.InMemoryProfileRepository;
import com.javamatch.infrastructure.repo.InMemoryTaskRepository;
import com.javamatch.infrastructure.repo.InMemoryUserRepository;
import com.javamatch.infrastructure.repo.ProfileRepository;
import com.javamatch.infrastructure.repo.TaskRepository;
import com.javamatch.infrastructure.repo.UserRepository;
import com.javamatch.infrastructure.seed.DataSeeder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public UserRepository userRepository() {
        return new InMemoryUserRepository();
    }

    @Bean
    public ProfileRepository profileRepository() {
        return new InMemoryProfileRepository();
    }

    @Bean
    public TaskRepository taskRepository() {
        return new InMemoryTaskRepository();
    }

    @Bean
    public AttemptRepository attemptRepository() {
        return new InMemoryAttemptRepository();
    }

    @Bean
    public TaskEvaluationService taskEvaluationService() {
        return new TaskEvaluationService();
    }

    @Bean
    public MatchingAlgorithm matchingAlgorithm() {
        return new MatchingAlgorithm();
    }

    @Bean
    public DataSeeder dataSeeder(UserRepository userRepository,
                                 ProfileRepository profileRepository,
                                 TaskRepository taskRepository,
                                 AttemptRepository attemptRepository) {
        return new DataSeeder(userRepository, profileRepository, taskRepository, attemptRepository);
    }

    @Bean
    public CommandLineRunner seedData(DataSeeder dataSeeder) {
        return args -> dataSeeder.seedIfEmpty();
    }
}
