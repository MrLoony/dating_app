package com.javamatch.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class User {

    private final UUID id;
    private final String email;

    public User(UUID id, String email) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof User user)) {
            return false;
        }
        return id.equals(user.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
