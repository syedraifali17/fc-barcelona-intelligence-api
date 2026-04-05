package com.barca.api.dto.request;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreateGoalRequest {
    private Integer minute;
    private Boolean isOwnGoal;
    private Long playerId;
    private Long matchId;
}