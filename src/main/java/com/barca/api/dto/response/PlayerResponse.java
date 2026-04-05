package com.barca.api.dto.response;
import com.barca.api.entities.Position;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor
@AllArgsConstructor
public class PlayerResponse {
    private Long id;
    private String name;
    private int shirtNumber;
    private Position position;
    private String nationality;
    private LocalDate dateOfBirth;
    private String teamName;
}