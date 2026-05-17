package com.example.sports.controller;

import com.example.sports.model.Game;
import com.example.sports.model.Team;
import com.example.sports.repository.GameRepository;
import com.example.sports.repository.TeamRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/admin/games")
public class AdminController {

    private final GameRepository gameRepository;
    private final TeamRepository teamRepository;

    public AdminController(GameRepository gameRepository, TeamRepository teamRepository) {
        this.gameRepository = gameRepository;
        this.teamRepository = teamRepository;
    }

    @GetMapping
    public String adminGames(Model model) {
        model.addAttribute("games", gameRepository.findAll());
        return "admin-games";
    }

    @GetMapping("/new")
    public String newGame(Model model) {
        model.addAttribute("game", new Game());
        model.addAttribute("teams", teamRepository.findAll());
        return "game-form";
    }

    @GetMapping("/edit/{id}")
    public String editGame(@PathVariable Long id, Model model) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Гру не знайдено"));

        model.addAttribute("game", game);
        model.addAttribute("teams", teamRepository.findAll());
        return "game-form";
    }

    @PostMapping("/save")
    public String saveGame(
            @RequestParam(required = false) Long id,
            @RequestParam Long firstTeamId,
            @RequestParam Long secondTeamId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime gameDate,
            @RequestParam String location,
            @RequestParam String status
    ) {
        Team firstTeam = teamRepository.findById(firstTeamId)
                .orElseThrow(() -> new IllegalArgumentException("Першу команду не знайдено"));

        Team secondTeam = teamRepository.findById(secondTeamId)
                .orElseThrow(() -> new IllegalArgumentException("Другу команду не знайдено"));

        Game game;

        if (id != null) {
            game = gameRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Гру не знайдено"));
        } else {
            game = new Game();
        }

        game.setFirstTeam(firstTeam);
        game.setSecondTeam(secondTeam);
        game.setGameDate(gameDate);
        game.setLocation(location);
        game.setStatus(status);

        gameRepository.save(game);

        return "redirect:/admin/games";
    }

    @GetMapping("/delete/{id}")
    public String deleteGame(@PathVariable Long id) {
        gameRepository.deleteById(id);
        return "redirect:/admin/games";
    }
}
