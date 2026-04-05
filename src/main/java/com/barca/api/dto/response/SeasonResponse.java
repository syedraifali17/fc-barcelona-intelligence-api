package com.barca.api.dto.response;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SeasonResponse {
    private Long id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
}