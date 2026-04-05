package com.barca.api.controllers;

import com.barca.api.Services.GoalService;
import com.barca.api.dto.request.CreateGoalRequest;
import com.barca.api.dto.response.GoalResponse;
import com.barca.api.dto.response.TeamResponse;
import com.barca.api.entities.Goal;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Goals", description = "Record and retrieve goal events per match")
@RequestMapping("/api/goals")
public class GoalController {

    private final GoalService goalService;

    public GoalController( GoalService goalService) {
        this.goalService = goalService;
    }

    @GetMapping
    public ResponseEntity<List<GoalResponse>> getAllGoals() {
        List<GoalResponse> responses = goalService.getAllGoals()
                .stream()
                .map(goalService::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GoalResponse> getGoalById(@PathVariable Long id) {
        Goal goal = goalService.getGoalById(id);
        return ResponseEntity.ok(goalService.toResponse(goal));
    }

    @PostMapping
    public ResponseEntity<GoalResponse> createGoal(@RequestBody CreateGoalRequest goalRequest) {
        Goal goal = goalService.toEntity(goalRequest);
        Goal savedGoal = goalService.createGoal(goal);
        GoalResponse response = goalService.toResponse(savedGoal);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

