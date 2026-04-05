package com.barca.api.controllers;

import com.barca.api.Services.SeasonService;
import com.barca.api.dto.request.CreateSeasonRequest;
import com.barca.api.dto.response.SeasonResponse;
import com.barca.api.entities.Season;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Seasons", description = "Manage La Liga seasons")
@RequestMapping("/api/seasons")
public class SeasonController {

    private final SeasonService seasonService;

    public SeasonController(SeasonService seasonService) {
        this.seasonService = seasonService;
    }

    @GetMapping
    @Operation(summary = "Get all seasons", description = "Returns all La Liga seasons")
    public ResponseEntity<List<SeasonResponse>> getAllSeasons() {
        List<SeasonResponse> responses = seasonService.getAllSeasons()
                .stream()
                .map(seasonService::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get season by ID", description = "Returns a single season by its ID")
    public ResponseEntity<SeasonResponse> getSeasonById(@PathVariable Long id) {
        Season season = seasonService.getSeasonById(id);
        return ResponseEntity.ok(seasonService.toResponse(season));
    }

    @PostMapping
    @Operation(summary = "Create a season", description = "Creates a new La Liga season — requires ADMIN token")
    public ResponseEntity<SeasonResponse> createSeason(@RequestBody CreateSeasonRequest request) {
        Season season = seasonService.toEntity(request);
        Season savedSeason = seasonService.createSeason(season);
        SeasonResponse response = seasonService.toResponse(savedSeason);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

