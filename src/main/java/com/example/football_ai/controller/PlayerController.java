package com.example.football_ai.controller;

import com.example.football_ai.model.Player;
import com.example.football_ai.repository.PlayerRepository;
import com.example.football_ai.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
public class PlayerController {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private PlayerService playerService;

    @GetMapping("/api/scout-role")
    @ResponseBody
    public List<Player> scoutRole(
            @RequestParam String pos,
            @RequestParam String role,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam(required = false) Integer minHeight,
            @RequestParam(required = false, defaultValue = "") String foot,
            @RequestParam(required = false) Integer attWorkRate,
            @RequestParam(required = false) Integer defWorkRate) {

        return playerService.findPlayersByRoleTask(
                pos, role, minAge, maxAge, minHeight, foot, attWorkRate, defWorkRate
        );
    }

    @GetMapping("/api/search")
    @ResponseBody
    public List<Player> searchPlayers(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "") String pos,
            @RequestParam(defaultValue = "") String club,
            @RequestParam(defaultValue = "") String league,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge) {

        return playerRepository.searchGeneral(name, pos, club, league, minAge, maxAge);
    }

    @GetMapping("/squad")
    public String showSquadBuilder(Model model) {
        model.addAttribute("clubs", playerRepository.findDistinctClubs());
        model.addAttribute("leagues", playerRepository.findDistinctLeagues());
        model.addAttribute("traits", Arrays.asList(
                "One-touch pass", "Through Passing", "Weighted Pass", "Pinpoint Crossing",
                "Outside Curler", "Long Range Shooting", "First-time Shot", "Acrobatic Clear",
                "Heading", "Man Marking", "Interception", "Blocker", "Aerial Superiority"
        ));
        return "squad-builder";
    }
}