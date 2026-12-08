package com.joyfe.footballmanager.model;

// Recurso secundario. teamId es el id del equipo al que pertenece.
public record Player(Long id, String name, Position position, int shirtNumber, int age,
                     String nationality, PlayerStatus status, Long teamId) {

    // al ser record no se puede modificar, así que devuelvo uno nuevo con el estado cambiado
    public Player withStatus(PlayerStatus newStatus) {
        return new Player(id, name, position, shirtNumber, age, nationality, newStatus, teamId);
    }
}
