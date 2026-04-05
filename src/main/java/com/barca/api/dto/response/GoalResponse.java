package com.barca.api.dto.response;



import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class GoalResponse {
    private Long id;
    private Integer minute;
    private Boolean isOwnGoal;
    private String playerName;
    private Long matchId;
}