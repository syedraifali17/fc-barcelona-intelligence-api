package com.barca.api.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTeamRequest {

    @NotNull
    private String name;

    @NotNull
    private String shortCode;

    @NotNull
    private String city;

    @NotNull
    private int foundedYear;


}
