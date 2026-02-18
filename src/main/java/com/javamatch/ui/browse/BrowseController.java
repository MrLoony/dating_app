package com.javamatch.ui.browse;

import com.javamatch.application.service.BrowseAppService;
import com.javamatch.application.service.ProfileCard;
import com.javamatch.application.service.ProgressAppService;
import com.javamatch.domain.enums.Skill;
import com.javamatch.domain.model.Profile;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BrowseController {

    private final BrowseAppService browseAppService;
    private final ProgressAppService progressAppService;

    public BrowseController(
        BrowseAppService browseAppService,
        ProgressAppService progressAppService
    ) {
        this.browseAppService = browseAppService;
        this.progressAppService = progressAppService;
    }

    @GetMapping("/browse")
    public String browse(
        @RequestParam(name = "skill", required = false) String skill,
        Model model
    ) {
        List<ProfileCard> cards = browseAppService.listCandidates();
        Skill requestedSkill = parseSkill(skill);

        if (requestedSkill != null) {
            cards = cards
                .stream()
                .filter(card -> card.interests().contains(requestedSkill))
                .toList();
        }

        model.addAttribute("cards", cards);
        model.addAttribute("activeSkill", requestedSkill);
        model.addAttribute(
            "seniorUnlocked",
            browseAppService.isSeniorPoolUnlocked()
        );
        int myScore = progressAppService.myTotalScore();
        model.addAttribute("myScore", myScore);
        model.addAttribute("progressPercent", toProgressPercent(myScore));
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

    private int toProgressPercent(int score) {
        return (int) Math.round(
            (Math.min(score, ProgressAppService.SENIOR_POOL_UNLOCK_SCORE) *
                    100.0) /
                ProgressAppService.SENIOR_POOL_UNLOCK_SCORE
        );
    }
}
