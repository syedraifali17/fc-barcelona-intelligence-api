package com.barca.api.dto.response;

import com.barca.api.entities.Match;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MatchdayResponse {
    private Long id;
    private int matchdayNumber;
    private String seasonName;
}