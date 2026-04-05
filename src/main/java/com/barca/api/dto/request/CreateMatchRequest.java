package com.barca.api.dto.request;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreateMatchRequest {
    private Long homeTeamId;
    private Long awayTeamId;
    private Long matchdayId;
}