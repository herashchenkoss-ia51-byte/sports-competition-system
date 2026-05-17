package com.example.sports.controller;

import com.example.sports.model.Game;
import com.example.sports.repository.GameRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class GameController {

    private final GameRepository gameRepository;

    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @GetMapping({"/", "/schedule"})
    public String schedule(Model model) {
        model.addAttribute("games", gameRepository.findAll());
        return "schedule";
    }

    @GetMapping("/search")
    public String search(@RequestParam("teamName") String teamName, Model model) {
        List<Game> games = gameRepository
                .findByFirstTeam_NameContainingIgnoreCaseOrSecondTeam_NameContainingIgnoreCase(
                        teamName,
                        teamName
                );

        model.addAttribute("games", games);
        model.addAttribute("teamName", teamName);

        return "schedule";
    }
}

