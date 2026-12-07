package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.PlayerStatus;
import com.joyfe.footballmanager.model.Position;

// Cuerpo JSON para crear un jugador. El teamId va en el cuerpo, no en la ruta.
// El id no viene: lo genera el repositorio. Si no se envía status, el jugador empieza ACTIVE.
public record PlayerRequest(String name, Position position, int shirtNumber, int age,
                            String nationality, PlayerStatus status, Long teamId) {
}
