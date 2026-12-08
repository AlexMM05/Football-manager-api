package com.joyfe.footballmanager.mapper;

import com.joyfe.footballmanager.dto.TeamRequest;
import com.joyfe.footballmanager.dto.TeamResponse;
import com.joyfe.footballmanager.model.Team;
import org.springframework.stereotype.Component;

@Component
public class TeamMapper {

    // el id lo paso aparte porque no viene en el request
    public Team toEntity(Long id, TeamRequest request) {
        return new Team(id, request.name(), request.city(), request.stadium(),
                request.foundedYear(), request.league(), request.professional());
    }

    public TeamResponse toResponse(Team team) {
        return new TeamResponse(team.id(), team.name(), team.city(), team.stadium(),
                team.foundedYear(), team.league(), team.professional());
    }
}
