package com.barca.api.Services;

import com.barca.api.dto.request.CreateSeasonRequest;
import com.barca.api.dto.response.SeasonResponse;
import com.barca.api.entities.Season;
import com.barca.api.exception.ResourceNotFoundException;
import com.barca.api.repositories.SeasonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeasonService {

    private final SeasonRepository seasonRepository;

    public SeasonService(SeasonRepository seasonRepository){
        this.seasonRepository = seasonRepository;
    }

    public Season getSeasonById(Long id){
        return seasonRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Season does not exist"));
    }
    public Season createSeason(Season season){
        return seasonRepository.save(season);
    }
    public List<Season> getAllSeasons(){
        return seasonRepository.findAll();
    }

    public Season toEntity(CreateSeasonRequest request) {
        Season season = new Season();
        season.setName(request.getName());
        season.setStartDate(request.getStartDate());
        season.setEndDate(request.getEndDate());
        return season;
    }

    public SeasonResponse toResponse(Season season) {
        SeasonResponse response = new SeasonResponse();
        response.setId(season.getId());
        response.setName(season.getName());
        response.setStartDate(season.getStartDate());
        response.setEndDate(season.getEndDate());
        return response;
    }


}
