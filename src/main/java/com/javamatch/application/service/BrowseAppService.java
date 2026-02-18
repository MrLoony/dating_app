package com.javamatch.application.service;

import com.javamatch.application.exception.NotFoundException;
import com.javamatch.domain.model.Profile;
import com.javamatch.infrastructure.repo.ProfileRepository;
import com.javamatch.infrastructure.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class BrowseAppService {

    public static final UUID ME_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;

    public BrowseAppService(UserRepository userRepository, ProfileRepository profileRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    public List<ProfileCard> listCandidates() {
        Comparator<ProfileCard> comparator = Comparator
                .comparing((ProfileCard p) -> p.claimedLevel().ordinal()).reversed()
                .thenComparing(ProfileCard::experienceYears, Comparator.reverseOrder())
                .thenComparing(ProfileCard::displayName, String.CASE_INSENSITIVE_ORDER);

        return userRepository.findAll().stream()
                .map(user -> user.getId())
                .filter(userId -> !ME_USER_ID.equals(userId))
                .map(profileRepository::findByUserId)
                .flatMap(Optional -> Optional.stream())
                .map(profile -> new ProfileCard(
                        profile.getUserId(),
                        profile.getDisplayName(),
                        profile.getCity(),
                        profile.getExperienceYears(),
                        profile.getClaimedLevel(),
                        profile.getInterests()
                ))
                .sorted(comparator)
                .toList();
    }

    public Profile getProfile(UUID userId) {
        return profileRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("Profile not found for userId=" + userId));
    }
}
