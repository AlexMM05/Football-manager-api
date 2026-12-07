package com.joyfe.footballmanager.mapper;

import com.joyfe.footballmanager.dto.PlayerRequest;
import com.joyfe.footballmanager.dto.PlayerResponse;
import com.joyfe.footballmanager.model.Player;
import com.joyfe.footballmanager.model.PlayerStatus;
import org.springframework.stereotype.Component;

// Convierte entre el modelo Player y sus DTOs.
@Component
public class PlayerMapper {

    // El id lo genera el repositorio y se recibe aparte. Si no viene status, el jugador está ACTIVE.
    public Player toEntity(Long id, PlayerRequest request) {
        PlayerStatus status = request.status() != null ? request.status() : PlayerStatus.ACTIVE;
        return new Player(id, request.name(), request.position(), request.shirtNumber(), request.age(),
                request.nationality(), status, request.teamId());
    }

    // El nombre del equipo no está en Player: lo pasa el servicio, que es quien busca el equipo
    public PlayerResponse toResponse(Player player, String teamName) {
        return new PlayerResponse(player.id(), player.name(), player.position(), player.shirtNumber(),
                player.age(), player.nationality(), player.status(), player.teamId(), teamName);
    }
}
