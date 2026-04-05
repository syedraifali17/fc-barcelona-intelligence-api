package com.barca.api.Services;

import com.barca.api.dto.request.CreateTeamRequest;
import com.barca.api.dto.response.TeamResponse;
import com.barca.api.entities.Team;
import com.barca.api.exception.ResourceNotFoundException;
import com.barca.api.repositories.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TeamService {

    private final TeamRepository teamRepository;

    public TeamService(TeamRepository teamRepository){
        this.teamRepository = teamRepository;
    }

    public Team createTeam(Team team){
        return teamRepository.save(team);
    }
    public Team getTeamById(Long id){
        return teamRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Team does not exist"));
    }
    public List<Team> getAllTeams(){
        return teamRepository.findAll();
    }

    //Converting DTO to Entity
    public Team toEntity(CreateTeamRequest request){
        Team team = new Team();
        team.setName(request.getName());
        team.setShortCode(request.getShortCode());
        team.setCity(request.getCity());
        team.setFoundedYear(request.getFoundedYear());
        return team;
    }

    //Converting Entity to response
    public TeamResponse toResponse(Team team){
        TeamResponse response = new TeamResponse();
        response.setCity(team.getCity());
        response.setShortCode(team.getShortCode());
        response.setName(team.getName());
        response.setFoundedYear(team.getFoundedYear());
        return response;
    }



}
