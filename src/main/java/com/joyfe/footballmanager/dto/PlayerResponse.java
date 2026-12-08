package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.PlayerStatus;
import com.joyfe.footballmanager.model.Position;

// teamName no está en el modelo Player, lo añado para que el cliente vea el nombre del equipo
public record PlayerResponse(Long id, String name, Position position, int shirtNumber, int age,
                             String nationality, PlayerStatus status, Long teamId, String teamName) {
}
