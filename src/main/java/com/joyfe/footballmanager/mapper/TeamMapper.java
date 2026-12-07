package com.joyfe.footballmanager.mapper;

import com.joyfe.footballmanager.dto.TeamRequest;
import com.joyfe.footballmanager.dto.TeamResponse;
import com.joyfe.footballmanager.model.Team;
import org.springframework.stereotype.Component;

// Convierte entre el modelo Team y sus DTOs. Es el único sitio que conoce los dos lados.
// @Component: Spring crea un único objeto y lo inyecta en TeamService por su constructor.
@Component
public class TeamMapper {

    // El id no viene en la petición: lo recibe aparte (nuevo en el POST, el de la ruta en el PUT)
    public Team toEntity(Long id, TeamRequest request) {
        return new Team(id, request.name(), request.city(), request.stadium(),
                request.foundedYear(), request.league(), request.professional());
    }

    public TeamResponse toResponse(Team team) {
        return new TeamResponse(team.id(), team.name(), team.city(), team.stadium(),
                team.foundedYear(), team.league(), team.professional());
    }
}
