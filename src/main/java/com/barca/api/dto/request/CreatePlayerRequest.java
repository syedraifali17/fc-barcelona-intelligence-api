package com.barca.api.dto.request;

import com.barca.api.entities.Position;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreatePlayerRequest {
    private String name;
    private int shirtNumber;
    private Position position;
    private String nationality;
    private LocalDate dateOfBirth;
    private Long teamId;
}