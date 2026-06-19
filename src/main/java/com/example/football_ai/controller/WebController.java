package com.example.football_ai.controller;

import com.example.football_ai.model.Player;
import com.example.football_ai.repository.PlayerRepository;
import com.example.football_ai.service.TransfermarktService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebController {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private TransfermarktService apiImageService;

    @GetMapping("/player")
    public String showPlayerDetail(@RequestParam("name") String name, Model model) {
        Player localPlayer = playerRepository.findByShortName(name);
        model.addAttribute("player", localPlayer);

        String imageUrl = apiImageService.getPlayerImage(name);

        if (imageUrl == null || imageUrl.isEmpty()) {
            imageUrl = "https://www.transfermarkt.com/assets/images/placeholder/placeholder_player.png";
        }
        model.addAttribute("imageUrl", imageUrl);

        return "player-detail";
    }
}