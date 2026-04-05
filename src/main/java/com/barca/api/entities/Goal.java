package com.barca.api.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer minute;

    private Boolean Owngoal;
    private Boolean Penalty;

    @ManyToOne
    @JoinColumn(name = "players_id")
    private Player player;


    @ManyToOne
    @JoinColumn(name = "matches_id")
    private Match match;

}
