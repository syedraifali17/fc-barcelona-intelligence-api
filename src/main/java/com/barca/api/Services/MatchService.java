package com.barca.api.Services;

import com.barca.api.dto.request.CreateMatchRequest;
import com.barca.api.dto.response.MatchResponse;
import com.barca.api.entities.Match;
import com.barca.api.entities.Matchday;
import com.barca.api.entities.Team;
import com.barca.api.exception.ResourceNotFoundException;
import com.barca.api.repositories.MatchRepository;
import com.barca.api.repositories.MatchdayRepository;
import com.barca.api.repositories.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService {

    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;
    private final MatchdayRepository matchdayRepository;

    public MatchService(MatchRepository matchRepository, TeamRepository teamRepository, MatchdayRepository matchdayRepository) {
        this.matchRepository = matchRepository;
        this.teamRepository = teamRepository;
        this. matchdayRepository = matchdayRepository;
    }

    public Match createMatch(Match match) {
        return matchRepository.save(match);
    }

    public Match getMatchById(Long id) {
        return matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match does not exist"));
    }

    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    // Converts Request to Entity
    public Match toEntity(CreateMatchRequest request) {
        Match match = new Match();
        Team homeTeam = teamRepository.findById(request.getHomeTeamId())
                .orElseThrow(() -> new RuntimeException("Home team not found"));
        Team awayTeam = teamRepository.findById(request.getAwayTeamId())
                .orElseThrow(() -> new RuntimeException("Away team not found"));
        Matchday matchday = matchdayRepository.findById(request.getMatchdayId())
                .orElseThrow(() -> new RuntimeException("Matchday not found"));
        match.setHomeTeam(homeTeam);
        match.setAwayTeam(awayTeam);
        match.setMatchday(matchday);
        match.setStatus(Match.MatchStatus.SCHEDULED);
        return match;
    }
    // Converts Entity to Response
    public MatchResponse toResponse(Match match) {
        MatchResponse response = new MatchResponse();
        response.setId(match.getId());
        response.setHomeTeamName(match.getHomeTeam().getName());
        response.setAwayTeamName(match.getAwayTeam().getName());
        response.setHomeScore(match.getHomeScore());
        response.setAwayScore(match.getAwayScore());
        response.setStatus(match.getStatus());
        response.setMatchdayNumber(match.getMatchday().getMatchdayNumber());
        return response;
    }
}