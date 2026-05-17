package com.example.sports;

import com.example.sports.model.Game;
import com.example.sports.model.GameResult;
import com.example.sports.model.Team;
import com.example.sports.repository.GameRepository;
import com.example.sports.repository.GameResultRepository;
import com.example.sports.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TeamRepository teamRepository;
    private final GameRepository gameRepository;
    private final GameResultRepository gameResultRepository;

    public DataInitializer(
            TeamRepository teamRepository,
            GameRepository gameRepository,
            GameResultRepository gameResultRepository
    ) {
        this.teamRepository = teamRepository;
        this.gameRepository = gameRepository;
        this.gameResultRepository = gameResultRepository;
    }

    @Override
    public void run(String... args) {
        Team team1 = new Team();
        team1.setName("Динамо");
        team1.setCity("Київ");
        team1.setSportType("Футбол");

        Team team2 = new Team();
        team2.setName("Шахтар");
        team2.setCity("Донецьк");
        team2.setSportType("Футбол");

        Team team3 = new Team();
        team3.setName("Сокіл");
        team3.setCity("Київ");
        team3.setSportType("Хокей");

        Team team4 = new Team();
        team4.setName("Барком");
        team4.setCity("Львів");
        team4.setSportType("Волейбол");

        teamRepository.save(team1);
        teamRepository.save(team2);
        teamRepository.save(team3);
        teamRepository.save(team4);

        Game game1 = new Game();
        game1.setFirstTeam(team1);
        game1.setSecondTeam(team2);
        game1.setGameDate(LocalDateTime.of(2026, 5, 20, 18, 30));
        game1.setLocation("Стадіон Олімпійський");
        game1.setStatus("Завершена");

        Game game2 = new Game();
        game2.setFirstTeam(team3);
        game2.setSecondTeam(team4);
        game2.setGameDate(LocalDateTime.of(2026, 5, 22, 16, 0));
        game2.setLocation("Палац спорту");
        game2.setStatus("Запланована");

        gameRepository.save(game1);
        gameRepository.save(game2);

        GameResult result1 = new GameResult();
        result1.setGame(game1);
        result1.setFirstTeamScore(2);
        result1.setSecondTeamScore(1);
        result1.setWinner("Динамо");

        gameResultRepository.save(result1);
    }
}