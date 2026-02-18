package com.javamatch.domain.model;

import com.javamatch.domain.enums.Level;
import com.javamatch.domain.enums.Skill;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public final class Profile {

    private final UUID userId;
    private final String displayName;
    private final String city;
    private final String timezone;
    private final String bio;
    private final int experienceYears;
    private final Level claimedLevel;
    private final Set<Skill> interests;

    public Profile(UUID userId,
                   String displayName,
                   String city,
                   String timezone,
                   String bio,
                   int experienceYears,
                   Level claimedLevel,
                   Set<Skill> interests) {
        this.userId = Objects.requireNonNull(userId, "userId must not be null");

        if (displayName == null || displayName.isBlank()) {
            throw new IllegalArgumentException("displayName must not be blank");
        }
        if (experienceYears < 0 || experienceYears > 50) {
            throw new IllegalArgumentException("experienceYears must be in range 0..50");
        }
        if (interests == null) {
            throw new IllegalArgumentException("interests must not be null");
        }

        this.displayName = displayName;
        this.city = city;
        this.timezone = timezone;
        this.bio = bio;
        this.experienceYears = experienceYears;
        this.claimedLevel = claimedLevel;
        this.interests = Collections.unmodifiableSet(new HashSet<>(interests));
    }

    public UUID getUserId() {
        return userId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCity() {
        return city;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getBio() {
        return bio;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public Level getClaimedLevel() {
        return claimedLevel;
    }

    public Set<Skill> getInterests() {
        return interests;
    }
}
