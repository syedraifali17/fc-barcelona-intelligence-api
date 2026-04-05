package com.barca.api.seeder;

import com.barca.api.entities.*;
import com.barca.api.repositories.*;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder implements ApplicationRunner {

    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;
    private final SeasonRepository seasonRepository;
    private final MatchdayRepository matchdayRepository;

    public DataSeeder(TeamRepository teamRepository,
                      PlayerRepository playerRepository,
                      SeasonRepository seasonRepository,
                      MatchdayRepository matchdayRepository) {
        this.teamRepository = teamRepository;
        this.playerRepository = playerRepository;
        this.seasonRepository = seasonRepository;
        this.matchdayRepository = matchdayRepository;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        seedSeason();
        seedTeams();
        seedPlayers();
        seedMatchdays();
    }

    private void seedSeason() {
        if (seasonRepository.count() == 0) {
            Season season = new Season();
            season.setName("2024/25");
            season.setStartDate(LocalDate.of(2024, 8, 1));
            season.setEndDate(LocalDate.of(2025, 6, 1));
            seasonRepository.save(season);
        }
    }

    private void seedTeams() {
        if (teamRepository.count() == 0) {
            List<String[]> teams = List.of(
                    new String[]{"FC Barcelona", "FCB", "Barcelona"},
                    new String[]{"Real Madrid", "RMA", "Madrid"},
                    new String[]{"Atletico Madrid", "ATM", "Madrid"},
                    new String[]{"Sevilla FC", "SEV", "Sevilla"},
                    new String[]{"Real Betis", "BET", "Sevilla"},
                    new String[]{"Valencia CF", "VAL", "Valencia"},
                    new String[]{"Villarreal CF", "VIL", "Villarreal"},
                    new String[]{"Athletic Club", "ATH", "Bilbao"},
                    new String[]{"Real Sociedad", "RSO", "San Sebastian"},
                    new String[]{"Getafe CF", "GET", "Getafe"},
                    new String[]{"Rayo Vallecano", "RAY", "Madrid"},
                    new String[]{"Osasuna", "OSA", "Pamplona"},
                    new String[]{"Celta Vigo", "CEL", "Vigo"},
                    new String[]{"Cadiz CF", "CAD", "Cadiz"},
                    new String[]{"Granada CF", "GRA", "Granada"},
                    new String[]{"Deportivo Alaves", "ALA", "Vitoria"},
                    new String[]{"UD Las Palmas", "LPA", "Las Palmas"},
                    new String[]{"Girona FC", "GIR", "Girona"},
                    new String[]{"RCD Mallorca", "MAL", "Palma"},
                    new String[]{"RC Celta", "CLT", "Vigo"}
            );

            for (String[] t : teams) {
                Team team = new Team();
                team.setName(t[0]);
                team.setShortCode(t[1]);
                team.setCity(t[2]);
                team.setFoundedYear(1900);
                teamRepository.save(team);
            }
        }
    }

    private void seedPlayers() {
        if (playerRepository.count() == 0) {
            Team barca = teamRepository.findAll()
                    .stream()
                    .filter(t -> t.getName().equals("FC Barcelona"))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Barcelona not found"));

            List<Object[]> players = List.of(
                    new Object[]{"Marc-Andre ter Stegen", 1, Position.GOALKEEPER, "German", LocalDate.of(1992, 4, 30)},
                    new Object[]{"Inaki Pena", 13, Position.GOALKEEPER, "Spanish", LocalDate.of(1999, 3, 2)},
                    new Object[]{"Ronald Araujo", 4, Position.DEFENDER, "Uruguayan", LocalDate.of(1999, 3, 7)},
                    new Object[]{"Jules Kounde", 23, Position.DEFENDER, "French", LocalDate.of(1998, 11, 12)},
                    new Object[]{"Alejandro Balde", 3, Position.DEFENDER, "Spanish", LocalDate.of(2003, 10, 18)},
                    new Object[]{"Pau Cubarsi", 34, Position.DEFENDER, "Spanish", LocalDate.of(2007, 1, 22)},
                    new Object[]{"Eric Garcia", 24, Position.DEFENDER, "Spanish", LocalDate.of(2001, 1, 9)},
                    new Object[]{"Pedri", 8, Position.MIDFIELDER, "Spanish", LocalDate.of(2002, 11, 25)},
                    new Object[]{"Gavi", 6, Position.MIDFIELDER, "Spanish", LocalDate.of(2004, 5, 5)},
                    new Object[]{"Frenkie de Jong", 21, Position.MIDFIELDER, "Dutch", LocalDate.of(1997, 5, 12)},
                    new Object[]{"Dani Olmo", 20, Position.MIDFIELDER, "Spanish", LocalDate.of(1998, 5, 7)},
                    new Object[]{"Fermin Lopez", 16, Position.MIDFIELDER, "Spanish", LocalDate.of(2003, 3, 2)},
                    new Object[]{"Marc Casado", 14, Position.MIDFIELDER, "Spanish", LocalDate.of(2003, 10, 13)},
                    new Object[]{"Robert Lewandowski", 9, Position.FORWARD, "Polish", LocalDate.of(1988, 8, 21)},
                    new Object[]{"Raphinha", 11, Position.FORWARD, "Brazilian", LocalDate.of(1996, 12, 14)},
                    new Object[]{"Lamine Yamal", 19, Position.FORWARD, "Spanish", LocalDate.of(2007, 7, 13)},
                    new Object[]{"Ferran Torres", 7, Position.FORWARD, "Spanish", LocalDate.of(2000, 2, 29)},
                    new Object[]{"Ansu Fati", 10, Position.FORWARD, "Spanish", LocalDate.of(2002, 10, 31)},
                    new Object[]{"Vitor Roque", 25, Position.FORWARD, "Brazilian", LocalDate.of(2005, 2, 28)},
                    new Object[]{"Pablo Torre", 28, Position.MIDFIELDER, "Spanish", LocalDate.of(2003, 4, 4)}
            );

            for (Object[] p : players) {
                Player player = new Player();
                player.setName((String) p[0]);
                player.setShirtNumber((int) p[1]);
                player.setPosition((Position) p[2]);
                player.setNationality((String) p[3]);
                player.setDateOfBirth((LocalDate) p[4]);
                player.setTeam(barca);
                playerRepository.save(player);
            }
        }
    }

    private void seedMatchdays() {
        if (matchdayRepository.count() == 0) {
            Season season = seasonRepository.findAll().get(0);
            for (int i = 1; i <= 38; i++) {
                Matchday matchday = new Matchday();
                matchday.setMatchdayNumber(i);
                matchday.setSeason(season);
                matchdayRepository.save(matchday);
            }
        }
    }
}
