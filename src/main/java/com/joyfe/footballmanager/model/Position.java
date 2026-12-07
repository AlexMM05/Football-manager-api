package com.joyfe.footballmanager.model;

// Posición en el campo. Es el enum del filtro obligatorio: GET /api/v1/players?position=FORWARD
public enum Position {
    GOALKEEPER,
    DEFENDER,
    MIDFIELDER,
    FORWARD
}
