package com.barca.api.repositories;

import com.barca.api.entities.Matchday;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchdayRepository extends JpaRepository<Matchday,Long> {
}
