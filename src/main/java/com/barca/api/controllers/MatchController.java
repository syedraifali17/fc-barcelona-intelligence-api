package com.barca.api.controllers;

import com.barca.api.Services.MatchService;
import com.barca.api.dto.request.CreateMatchRequest;
import com.barca.api.dto.response.MatchResponse;
import com.barca.api.entities.Match;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Seasons", description = "Manage La Liga seasons")
@RequestMapping("/api/matches")
public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping
    @Operation(summary = "Get all matches", description = "Returns all scheduled and completed matches")
    public ResponseEntity<List<MatchResponse>> getAllMatches() {
        List<MatchResponse> responses = matchService.getAllMatches()
                .stream()
                .map(matchService::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get match by ID", description = "Returns a single match with score and teams")
    public ResponseEntity<MatchResponse> getMatchById(@PathVariable Long id) {
        Match match = matchService.getMatchById(id);
        return ResponseEntity.ok(matchService.toResponse(match));
    }

    @PostMapping
    @Operation(summary = "Schedule a match", description = "Creates a new match between two teams — requires ADMIN token")
    public ResponseEntity<MatchResponse> createMatch(@RequestBody CreateMatchRequest request) {
        Match match = matchService.toEntity(request);
        Match savedMatch = matchService.createMatch(match);
        MatchResponse response = matchService.toResponse(savedMatch);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
