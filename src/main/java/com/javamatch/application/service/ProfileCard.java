package com.javamatch.application.service;

import com.javamatch.domain.enums.Level;
import com.javamatch.domain.enums.Skill;

import java.util.Set;
import java.util.UUID;

public record ProfileCard(
        UUID userId,
        String displayName,
        String city,
        int experienceYears,
        Level claimedLevel,
        Set<Skill> interests
) {
}
