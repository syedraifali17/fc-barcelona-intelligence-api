package com.barca.api.Services;

import com.barca.api.dto.request.CreateMatchdayRequest;
import com.barca.api.dto.response.MatchdayResponse;
import com.barca.api.entities.Matchday;
import com.barca.api.entities.Season;
import com.barca.api.exception.ResourceNotFoundException;
import com.barca.api.repositories.MatchdayRepository;
import com.barca.api.repositories.SeasonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchDayService {

    private final MatchdayRepository matchdayRepository;
    private final SeasonRepository seasonRepository;

    public MatchDayService(MatchdayRepository matchdayRepository, SeasonRepository seasonRepository) {
        this.matchdayRepository = matchdayRepository;
        this.seasonRepository = seasonRepository;
    }

    public Matchday createMatchday(Matchday matchday) {
        return matchdayRepository.save(matchday);
    }

    public Matchday getMatchDayById(Long id) {
        return matchdayRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matchday does not exist"));
    }

    public List<Matchday> getAllMatchdays() {
        return matchdayRepository.findAll();
    }

    public Matchday toEntity(CreateMatchdayRequest request) {
        Matchday matchday = new Matchday();
        matchday.setMatchdayNumber(request.getMatchdayNumber());
        Season season = seasonRepository.findById(request.getSeasonId())
                .orElseThrow(() -> new RuntimeException("Season not found"));
        matchday.setSeason(season);
        return matchday;
    }

    public MatchdayResponse toResponse(Matchday matchday) {
        MatchdayResponse response = new MatchdayResponse();
        response.setId(matchday.getId());
        response.setMatchdayNumber(matchday.getMatchdayNumber());
        response.setSeasonName(matchday.getSeason().getName());
        return response;
    }
}