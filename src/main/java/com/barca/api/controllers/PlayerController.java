package com.barca.api.controllers;

import com.barca.api.Services.PlayerService;
import com.barca.api.dto.request.CreatePlayerRequest;
import com.barca.api.dto.response.PlayerResponse;
import com.barca.api.entities.Player;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@Tag(name = "Players", description = "Manage FC Barcelona squad")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    @Operation(summary = "Get full squad", description = "Returns all FC Barcelona players")
    public ResponseEntity<List<PlayerResponse>> getAllPlayers() {
        List<PlayerResponse> responses = playerService.getAllPlayers()
                .stream()
                .map(playerService::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a player", description = "Returns player by ID")
    public ResponseEntity<PlayerResponse> getPlayerById(@PathVariable Long id) {
        Player player = playerService.getPlayerById(id);
        return ResponseEntity.ok(playerService.toResponse(player));
    }

    @PostMapping
    @Operation(summary = "Adds a Player", description = "Adds a player to the database")
    public ResponseEntity<PlayerResponse> createPlayer(@RequestBody CreatePlayerRequest request) {
        Player player = playerService.toEntity(request);
        Player savedPlayer = playerService.createPlayer(player);
        PlayerResponse response = playerService.toResponse(savedPlayer);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
