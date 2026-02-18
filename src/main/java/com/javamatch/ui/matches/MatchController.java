package com.javamatch.ui.matches;

import com.javamatch.application.service.MatchAppService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MatchController {

    private final MatchAppService matchAppService;

    public MatchController(MatchAppService matchAppService) {
        this.matchAppService = matchAppService;
    }

    @GetMapping("/matches")
    public String matches(Model model) {
        model.addAttribute("matches", matchAppService.topMatchesForMe());
        return "matches";
    }
}
