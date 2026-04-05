package com.barca.api.dto.response;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
public class TeamResponse {
    @NotNull
    private Long id;
    @NotNull
    private String name;
    @NotNull
    private String shortCode;
    @NotNull
    private String city;
    @NotNull
    private int foundedYear;

}
