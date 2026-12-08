package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.PlayerStatus;
import com.joyfe.footballmanager.model.Position;

// el teamId va en el body. status es opcional (si no viene se pone ACTIVE)
public record PlayerRequest(String name, Position position, int shirtNumber, int age,
                            String nationality, PlayerStatus status, Long teamId) {
}
