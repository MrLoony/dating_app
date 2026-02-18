package com.javamatch.ui.profile;

import com.javamatch.application.exception.AppValidationException;
import com.javamatch.application.service.ProfileAppService;
import com.javamatch.application.service.ProgressAppService;
import com.javamatch.domain.enums.Level;
import com.javamatch.domain.enums.Skill;
import com.javamatch.domain.model.Profile;
import com.javamatch.ui.dto.ProfileForm;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfileController {

    private static final UUID ME_USER_ID = UUID.fromString(
        "00000000-0000-0000-0000-000000000001"
    );

    private final ProfileAppService profileAppService;
    private final ProgressAppService progressAppService;

    public ProfileController(
        ProfileAppService profileAppService,
        ProgressAppService progressAppService
    ) {
        this.profileAppService = profileAppService;
        this.progressAppService = progressAppService;
    }

    @GetMapping("/profile/edit")
    public String editProfile(Model model) {
        Profile myProfile = profileAppService.getMyProfile();
        model.addAttribute("profileForm", ProfileForm.fromProfile(myProfile));
        addReferenceData(model);
        return "profile_edit";
    }

    @PostMapping("/profile/edit")
    public String saveProfile(
        @Valid @ModelAttribute("profileForm") ProfileForm form,
        BindingResult bindingResult,
        Model model
    ) {
        if (bindingResult.hasErrors()) {
            addReferenceData(model);
            return "profile_edit";
        }

        try {
            profileAppService.updateMyProfile(form.toProfile(ME_USER_ID));
            return "redirect:/profile/edit?saved=1";
        } catch (AppValidationException ex) {
            bindingResult.reject("profile.error", ex.getMessage());
            addReferenceData(model);
            return "profile_edit";
        }
    }

    private void addReferenceData(Model model) {
        model.addAttribute("levels", Level.values());
        model.addAttribute("skills", Skill.values());
        model.addAttribute("myVector", progressAppService.mySkillVector());
    }
}
