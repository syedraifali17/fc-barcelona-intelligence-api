package com.barca.api.Services;


import com.barca.api.dto.request.CreatePlayerRequest;
import com.barca.api.dto.response.PlayerResponse;
import com.barca.api.entities.Player;
import com.barca.api.entities.Team;
import com.barca.api.exception.ResourceNotFoundException;
import com.barca.api.repositories.PlayerRepository;
import com.barca.api.repositories.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    private final TeamRepository teamRepository;

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository, TeamRepository teamRepository){
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
    }

    public Player createPlayer(Player player){
        return playerRepository.save(player);

    }

    public Player getPlayerById(Long id){
        return playerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Player does not exist"));
    }

    public List<Player> getAllPlayers(){
        return playerRepository.findAll();
    }
    public Player toEntity(CreatePlayerRequest request) {
        Player player = new Player();
        player.setName(request.getName());
        player.setShirtNumber(request.getShirtNumber());
        player.setPosition(request.getPosition());
        player.setNationality(request.getNationality());
        player.setDateOfBirth(request.getDateOfBirth());
        Team team = teamRepository.findById(request.getTeamId())
                .orElseThrow(() -> new RuntimeException("Team not found"));
        player.setTeam(team);
        return player;
    }

    public PlayerResponse toResponse(Player player) {
        PlayerResponse response = new PlayerResponse();
        response.setId(player.getId());
        response.setName(player.getName());
        response.setShirtNumber(player.getShirtNumber());
        response.setPosition(player.getPosition());
        response.setNationality(player.getNationality());
        response.setDateOfBirth(player.getDateOfBirth());
        response.setTeamName(player.getTeam().getName());
        return response;
    }

}
