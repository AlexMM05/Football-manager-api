package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.PlayerStatus;
import com.joyfe.footballmanager.model.Position;

// Lo que el cliente ve de un jugador. Añade teamName, que NO está en el modelo Player:
// para eso sirven los DTOs, para dar al cliente lo que necesita sin cambiar el modelo.
public record PlayerResponse(Long id, String name, Position position, int shirtNumber, int age,
                             String nationality, PlayerStatus status, Long teamId, String teamName) {
}
