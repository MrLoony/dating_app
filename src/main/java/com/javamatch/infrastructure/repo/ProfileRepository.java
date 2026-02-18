package com.javamatch.infrastructure.repo;

import com.javamatch.domain.model.Profile;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProfileRepository {

    Optional<Profile> findByUserId(UUID userId);

    void save(Profile profile);

    List<Profile> findAll();
}
