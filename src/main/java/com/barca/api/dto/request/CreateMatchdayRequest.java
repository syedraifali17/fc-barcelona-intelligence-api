package com.barca.api.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreateMatchdayRequest {
    private int matchdayNumber;
    private Long seasonId;
}