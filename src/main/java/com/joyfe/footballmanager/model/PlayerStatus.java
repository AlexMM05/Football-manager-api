package com.joyfe.footballmanager.model;

// Situación del jugador. Es el campo que cambiará la ampliación PATCH /api/v1/players/{id}
public enum PlayerStatus {
    ACTIVE,
    INJURED,
    SUSPENDED,
    LOANED
}
