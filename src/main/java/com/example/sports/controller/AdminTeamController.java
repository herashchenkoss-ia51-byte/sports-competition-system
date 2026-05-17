package com.example.sports.controller;

import com.example.sports.model.Team;
import com.example.sports.repository.TeamRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/teams")
public class AdminTeamController {

    private final TeamRepository teamRepository;

    public AdminTeamController(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @GetMapping
    public String teams(Model model) {
        model.addAttribute("teams", teamRepository.findAll());
        return "admin-teams";
    }

    @GetMapping("/new")
    public String newTeam(Model model) {
        model.addAttribute("team", new Team());
        return "team-form";
    }

    @GetMapping("/edit/{id}")
    public String editTeam(@PathVariable Long id, Model model) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Команду не знайдено"));

        model.addAttribute("team", team);
        return "team-form";
    }

    @PostMapping("/save")
    public String saveTeam(@ModelAttribute Team team) {
        teamRepository.save(team);
        return "redirect:/admin/teams";
    }

    @GetMapping("/delete/{id}")
    public String deleteTeam(@PathVariable Long id) {
        teamRepository.deleteById(id);
        return "redirect:/admin/teams";
    }
}