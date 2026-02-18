package com.javamatch.ui.matches;

import com.javamatch.application.service.MatchAppService;
import com.javamatch.application.service.ProgressAppService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MatchController {

    private final MatchAppService matchAppService;
    private final ProgressAppService progressAppService;

    public MatchController(
        MatchAppService matchAppService,
        ProgressAppService progressAppService
    ) {
        this.matchAppService = matchAppService;
        this.progressAppService = progressAppService;
    }

    @GetMapping("/matches")
    public String matches(Model model) {
        model.addAttribute("matches", matchAppService.topMatchesForMe());
        model.addAttribute(
            "seniorUnlocked",
            progressAppService.isSeniorPoolUnlocked()
        );
        int myScore = progressAppService.myTotalScore();
        model.addAttribute("myScore", myScore);
        model.addAttribute("progressPercent", toProgressPercent(myScore));
        return "matches";
    }

    private int toProgressPercent(int score) {
        return (int) Math.round(
            (Math.min(score, ProgressAppService.SENIOR_POOL_UNLOCK_SCORE) *
                    100.0) /
                ProgressAppService.SENIOR_POOL_UNLOCK_SCORE
        );
    }
}
