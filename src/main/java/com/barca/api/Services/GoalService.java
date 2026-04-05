package com.barca.api.Services;

import com.barca.api.dto.request.CreateGoalRequest;
import com.barca.api.dto.response.GoalResponse;
import com.barca.api.entities.Goal;
import com.barca.api.entities.Match;
import com.barca.api.entities.Player;
import com.barca.api.exception.ResourceNotFoundException;
import com.barca.api.repositories.GoalRepository;
import com.barca.api.repositories.MatchRepository;
import com.barca.api.repositories.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoalService {

    private final GoalRepository goalRepository;
    private final PlayerRepository playerRepository;
    private final MatchRepository matchRepository;

    public GoalService(GoalRepository goalRepository, PlayerRepository playerRepository, MatchRepository matchRepository) {
        this.goalRepository = goalRepository;
        this.playerRepository = playerRepository;
        this.matchRepository = matchRepository;
    }

    public Goal createGoal(Goal goal) {
        return goalRepository.save(goal);
    }

    public Goal getGoalById(Long id) {
        return goalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Goal does not exist"));
    }

    public List<Goal> getAllGoals() {
        return goalRepository.findAll();
    }

    public Goal toEntity(CreateGoalRequest request) {
        Goal goal = new Goal();
        goal.setMinute(request.getMinute());
        goal.setOwngoal(request.getIsOwnGoal());
        Player player = playerRepository.findById(request.getPlayerId())
                .orElseThrow(() -> new RuntimeException("Player not found"));
        Match match = matchRepository.findById(request.getMatchId())
                .orElseThrow(() -> new RuntimeException("Match not found"));
        goal.setPlayer(player);
        goal.setMatch(match);
        return goal;
    }

    public GoalResponse toResponse(Goal goal) {
        GoalResponse response = new GoalResponse();
        response.setId(goal.getId());
        response.setMinute(goal.getMinute());
        response.setIsOwnGoal(goal.getOwngoal());
        response.setPlayerName(goal.getPlayer().getName());
        response.setMatchId(goal.getMatch().getId());
        return response;
    }
}