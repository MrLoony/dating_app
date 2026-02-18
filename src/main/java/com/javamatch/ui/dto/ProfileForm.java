package com.javamatch.ui.dto;

import com.javamatch.domain.enums.Level;
import com.javamatch.domain.enums.Skill;
import com.javamatch.domain.model.Profile;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class ProfileForm {

    @NotBlank
    @Size(min = 2, max = 40)
    private String displayName;

    @Size(max = 40)
    private String city;

    @Size(max = 40)
    private String timezone;

    @Size(max = 300)
    private String bio;

    @NotNull
    @Min(0)
    @Max(50)
    private Integer experienceYears;

    @NotNull
    private Level claimedLevel;

    private List<Skill> interests;

    public static ProfileForm fromProfile(Profile profile) {
        ProfileForm form = new ProfileForm();
        form.setDisplayName(trimToEmpty(profile.getDisplayName()));
        form.setCity(trimToEmpty(profile.getCity()));
        form.setTimezone(trimToEmpty(profile.getTimezone()));
        form.setBio(trimToEmpty(profile.getBio()));
        form.setExperienceYears(profile.getExperienceYears());
        form.setClaimedLevel(profile.getClaimedLevel());
        form.setInterests(profile.getInterests().stream()
                .sorted((a, b) -> Integer.compare(a.ordinal(), b.ordinal()))
                .toList());
        return form;
    }

    public Profile toProfile(UUID userId) {
        Set<Skill> mappedInterests = interests == null ? Set.of() : new HashSet<>(interests);
        return new Profile(
                userId,
                trimToEmpty(displayName),
                trimToEmpty(city),
                trimToEmpty(timezone),
                trimToEmpty(bio),
                experienceYears == null ? 0 : experienceYears,
                claimedLevel,
                mappedInterests
        );
    }

    private static String trimToEmpty(String value) {
        return value == null ? "" : value.trim();
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public Level getClaimedLevel() {
        return claimedLevel;
    }

    public void setClaimedLevel(Level claimedLevel) {
        this.claimedLevel = claimedLevel;
    }

    public List<Skill> getInterests() {
        return interests == null ? List.of() : new ArrayList<>(interests);
    }

    public void setInterests(List<Skill> interests) {
        this.interests = interests == null ? null : new ArrayList<>(interests);
    }
}
