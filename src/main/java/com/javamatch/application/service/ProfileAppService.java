package com.javamatch.application.service;

import com.javamatch.application.exception.AppValidationException;
import com.javamatch.domain.enums.Level;
import com.javamatch.domain.model.Profile;
import com.javamatch.infrastructure.repo.ProfileRepository;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class ProfileAppService {

    public static final UUID ME_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final ProfileRepository profileRepository;

    public ProfileAppService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile getMyProfile() {
        return profileRepository.findByUserId(ME_USER_ID)
                .orElseGet(() -> {
                    Profile defaultProfile = new Profile(
                            ME_USER_ID,
                            "You",
                            "",
                            "UTC",
                            "",
                            0,
                            Level.JUNIOR,
                            Set.of()
                    );
                    profileRepository.save(defaultProfile);
                    return defaultProfile;
                });
    }

    public void updateMyProfile(Profile newProfile) {
        if (newProfile == null) {
            throw new AppValidationException("Profile must not be null");
        }
        if (!ME_USER_ID.equals(newProfile.getUserId())) {
            throw new AppValidationException("profile.userId must match current user");
        }
        profileRepository.save(newProfile);
    }
}
