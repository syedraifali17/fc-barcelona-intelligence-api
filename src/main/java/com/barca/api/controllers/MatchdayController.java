package com.barca.api.controllers;

import com.barca.api.Services.MatchDayService;
import com.barca.api.dto.request.CreateMatchdayRequest;
import com.barca.api.dto.response.MatchdayResponse;
import com.barca.api.entities.Matchday;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Seasons", description = "Manage La Liga seasons")
@RequestMapping("/api/matchdays")
public class MatchdayController {

    private final MatchDayService matchDayService;

    public MatchdayController(MatchDayService matchDayService) {
        this.matchDayService = matchDayService;
    }

    @GetMapping
    @Operation(summary = "Get all matchdays", description = "Returns all 38 matchdays for the current season")
    public ResponseEntity<List<MatchdayResponse>> getAllMatchdays() {
        List<MatchdayResponse> responses = matchDayService.getAllMatchdays()
                .stream()
                .map(matchDayService::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get matchday by ID", description = "Returns a single matchday by its ID")
    public ResponseEntity<MatchdayResponse> getMatchdayById(@PathVariable Long id) {
        Matchday matchday = matchDayService.getMatchDayById(id);
        return ResponseEntity.ok(matchDayService.toResponse(matchday));
    }

    @PostMapping
    @Operation(summary = "Create a matchday", description = "Creates a new matchday — requires ADMIN token")
    public ResponseEntity<MatchdayResponse> createMatchday(@RequestBody CreateMatchdayRequest request) {
        Matchday matchday = matchDayService.toEntity(request);
        Matchday savedMatchday = matchDayService.createMatchday(matchday);
        MatchdayResponse response = matchDayService.toResponse(savedMatchday);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
