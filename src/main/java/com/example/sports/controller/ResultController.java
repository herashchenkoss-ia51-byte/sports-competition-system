package com.example.sports.controller;

import com.example.sports.repository.GameResultRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ResultController {

    private final GameResultRepository gameResultRepository;

    public ResultController(GameResultRepository gameResultRepository) {
        this.gameResultRepository = gameResultRepository;
    }

    @GetMapping("/results")
    public String results(Model model) {
        model.addAttribute("results", gameResultRepository.findAll());
        return "results";
    }
}