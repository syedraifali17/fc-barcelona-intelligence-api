package com.barca.api.controllers;

import com.barca.api.Services.TeamService;
import com.barca.api.dto.request.CreateTeamRequest;
import com.barca.api.dto.response.TeamResponse;
import com.barca.api.entities.Team;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Teams", description = "Manage La Liga teams")
@RequestMapping("/api/teams")
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    @Operation(summary = "Get all La Liga teams", description = "Returns all 20 La Liga")
    public ResponseEntity<List<TeamResponse>> getAllTeams() {
        List<TeamResponse> responses = teamService.getAllTeams()
                .stream()
                .map(teamService::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get team by ID", description = "Returns a single team by its ID")
    public ResponseEntity<TeamResponse> getTeamById(@PathVariable Long id) {
        Team team = teamService.getTeamById(id);
        return ResponseEntity.ok(teamService.toResponse(team));
    }

    @PostMapping
    @Operation(summary = "Create a team", description = "Creates a new team — requires ADMIN token")
    public ResponseEntity<TeamResponse> createTeam(@RequestBody CreateTeamRequest request) {
        Team team = teamService.toEntity(request);
        Team savedTeam = teamService.createTeam(team);
        TeamResponse response = teamService.toResponse(savedTeam);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}