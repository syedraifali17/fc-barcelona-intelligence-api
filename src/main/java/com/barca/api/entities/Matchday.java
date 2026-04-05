package com.barca.api.entities;

import com.barca.api.entities.Season;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "matchdays")
@Getter
@Setter
@NoArgsConstructor
public class Matchday {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int matchdayNumber;

    @ManyToOne
    @JoinColumn(name = "season_id")
    private Season season;

    @OneToMany(mappedBy = "matchday")
    private List<Match> matches = new ArrayList<>();


}