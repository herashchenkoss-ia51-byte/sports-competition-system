package com.example.sports.repository;

import com.example.sports.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {

    List<Game> findByFirstTeam_NameContainingIgnoreCaseOrSecondTeam_NameContainingIgnoreCase(
            String firstTeamName,
            String secondTeamName
    );
}


