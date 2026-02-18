package com.javamatch.ui.browse;

import com.javamatch.application.service.BrowseAppService;
import com.javamatch.application.service.ProfileCard;
import com.javamatch.domain.enums.Skill;
import com.javamatch.domain.model.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;

@Controller
public class BrowseController {

    private final BrowseAppService browseAppService;

    public BrowseController(BrowseAppService browseAppService) {
        this.browseAppService = browseAppService;
    }

    @GetMapping("/browse")
    public String browse(@RequestParam(name = "skill", required = false) String skill,
                         Model model) {
        List<ProfileCard> cards = browseAppService.listCandidates();
        Skill requestedSkill = parseSkill(skill);

        if (requestedSkill != null) {
            cards = cards.stream()
                    .filter(card -> card.interests().contains(requestedSkill))
                    .toList();
        }

        model.addAttribute("cards", cards);
        model.addAttribute("activeSkill", requestedSkill);
        return "browse";
    }

    @GetMapping("/profiles/{userId}")
    public String profileView(@PathVariable UUID userId, Model model) {
        Profile profile = browseAppService.getProfile(userId);
        model.addAttribute("profile", profile);
        return "profile_view";
    }

    private Skill parseSkill(String rawSkill) {
        if (rawSkill == null || rawSkill.isBlank()) {
            return null;
        }
        try {
            return Skill.valueOf(rawSkill.trim().toUpperCase());
        } catch (IllegalArgumentException ignored) {
            return null;
        }
    }
}
