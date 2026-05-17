package com.example.sports.controller;

import com.example.sports.model.Game;
import com.example.sports.model.GameResult;
import com.example.sports.repository.GameRepository;
import com.example.sports.repository.GameResultRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/results")
public class AdminResultController {

    private final GameRepository gameRepository;
    private final GameResultRepository gameResultRepository;

    public AdminResultController(
            GameRepository gameRepository,
            GameResultRepository gameResultRepository
    ) {
        this.gameRepository = gameRepository;
        this.gameResultRepository = gameResultRepository;
    }

    @GetMapping("/game/{gameId}")
    public String resultForm(@PathVariable Long gameId, Model model) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Гру не знайдено"));

        GameResult result = gameResultRepository.findByGameId(gameId)
                .orElse(new GameResult());

        result.setGame(game);

        model.addAttribute("game", game);
        model.addAttribute("result", result);

        return "result-form";
    }

    @PostMapping("/save")
    public String saveResult(
            @RequestParam Long gameId,
            @RequestParam int firstTeamScore,
            @RequestParam int secondTeamScore
    ) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Гру не знайдено"));

        GameResult result = gameResultRepository.findByGameId(gameId)
                .orElse(new GameResult());

        result.setGame(game);
        result.setFirstTeamScore(firstTeamScore);
        result.setSecondTeamScore(secondTeamScore);

        if (firstTeamScore > secondTeamScore) {
            result.setWinner(game.getFirstTeam().getName());
        } else if (secondTeamScore > firstTeamScore) {
            result.setWinner(game.getSecondTeam().getName());
        } else {
            result.setWinner("Нічия");
        }

        game.setStatus("Завершена");

        gameRepository.save(game);
        gameResultRepository.save(result);

        return "redirect:/results";
    }
}