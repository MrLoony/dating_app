package com.javamatch.application.service;

import com.javamatch.application.exception.NotFoundException;
import com.javamatch.domain.enums.Level;
import com.javamatch.domain.model.Profile;
import com.javamatch.infrastructure.repo.ProfileRepository;
import com.javamatch.infrastructure.repo.UserRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class BrowseAppService {

    public static final UUID ME_USER_ID = UUID.fromString(
        "00000000-0000-0000-0000-000000000001"
    );

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final ProgressAppService progressAppService;

    public BrowseAppService(
        UserRepository userRepository,
        ProfileRepository profileRepository,
        ProgressAppService progressAppService
    ) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.progressAppService = progressAppService;
    }

    public List<ProfileCard> listCandidates() {
        boolean seniorUnlocked = progressAppService.isSeniorPoolUnlocked();
        Comparator<ProfileCard> comparator = Comparator.comparing(
            (ProfileCard p) -> p.claimedLevel().ordinal()
        )
            .reversed()
            .thenComparing(
                ProfileCard::experienceYears,
                Comparator.reverseOrder()
            )
            .thenComparing(
                ProfileCard::displayName,
                String.CASE_INSENSITIVE_ORDER
            );

        return userRepository
            .findAll()
            .stream()
            .map(user -> user.getId())
            .filter(userId -> !ME_USER_ID.equals(userId))
            .map(profileRepository::findByUserId)
            .flatMap(Optional::stream)
            .filter(
                profile ->
                    seniorUnlocked || profile.getClaimedLevel() != Level.SENIOR
            )
            .map(profile ->
                new ProfileCard(
                    profile.getUserId(),
                    profile.getDisplayName(),
                    profile.getCity(),
                    profile.getExperienceYears(),
                    profile.getClaimedLevel(),
                    profile.getInterests()
                )
            )
            .sorted(comparator)
            .toList();
    }

    public boolean isSeniorPoolUnlocked() {
        return progressAppService.isSeniorPoolUnlocked();
    }

    public Profile getProfile(UUID userId) {
        return profileRepository
            .findByUserId(userId)
            .orElseThrow(() ->
                new NotFoundException("Profile not found for userId=" + userId)
            );
    }
}
