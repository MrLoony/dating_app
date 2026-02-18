package com.javamatch.infrastructure.repo;

import com.javamatch.domain.model.User;

import java.util.UUID;

public interface UserRepository extends Repository<UUID, User> {
}
