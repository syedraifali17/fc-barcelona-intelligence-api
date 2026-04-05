package com.barca.api.entities;

import com.barca.api.entities.Team;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "players")
@Getter
@Setter
@NoArgsConstructor

public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int shirtNumber;

    @Enumerated(EnumType.STRING)
    private Position position;

    private String nationality;

    private LocalDate dateOfBirth;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;


}










