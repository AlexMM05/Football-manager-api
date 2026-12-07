package com.joyfe.footballmanager.model;

// Recurso secundario: un futbolista. Pertenece a un equipo porque guarda su id (teamId),
// igual que un préstamo guarda el id de su socio.
// Cumple el enunciado: más de 3 campos además del id y del teamId, y un enum (position) para el filtro.
public record Player(Long id, String name, Position position, int shirtNumber, int age,
                     String nationality, PlayerStatus status, Long teamId) {
}
