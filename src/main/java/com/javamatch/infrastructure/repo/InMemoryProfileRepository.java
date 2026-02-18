package com.javamatch.infrastructure.repo;

import com.javamatch.domain.model.Profile;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryProfileRepository implements ProfileRepository {

    private final Map<UUID, Profile> profiles = new ConcurrentHashMap<>();

    @Override
    public Optional<Profile> findByUserId(UUID userId) {
        return Optional.ofNullable(profiles.get(userId));
    }

    @Override
    public void save(Profile profile) {
        if (profile == null) {
            return;
        }
        profiles.put(profile.getUserId(), profile);
    }

    @Override
    public List<Profile> findAll() {
        return profiles.values().stream()
                .sorted((a, b) -> a.getUserId().compareTo(b.getUserId()))
                .toList();
    }
}
