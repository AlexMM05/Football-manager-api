package com.joyfe.footballmanager.mapper;

import com.joyfe.footballmanager.dto.PlayerRequest;
import com.joyfe.footballmanager.dto.PlayerResponse;
import com.joyfe.footballmanager.model.Player;
import com.joyfe.footballmanager.model.PlayerStatus;
import org.springframework.stereotype.Component;

@Component
public class PlayerMapper {

    public Player toEntity(Long id, PlayerRequest request) {
        // si no mandan status lo dejo en ACTIVE
        PlayerStatus status = request.status() != null ? request.status() : PlayerStatus.ACTIVE;
        return new Player(id, request.name(), request.position(), request.shirtNumber(), request.age(),
                request.nationality(), status, request.teamId());
    }

    // el nombre del equipo me lo pasa el servicio
    public PlayerResponse toResponse(Player player, String teamName) {
        return new PlayerResponse(player.id(), player.name(), player.position(), player.shirtNumber(),
                player.age(), player.nationality(), player.status(), player.teamId(), teamName);
    }
}
