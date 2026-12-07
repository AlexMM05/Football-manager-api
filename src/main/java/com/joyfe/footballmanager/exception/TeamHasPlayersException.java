package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// La lanza el servicio al intentar borrar un equipo que todavía tiene jugadores. Spring responde con un 409.
@ResponseStatus(HttpStatus.CONFLICT)
public class TeamHasPlayersException extends FootballManagerException {

    public TeamHasPlayersException(Long teamId, int players) {
        super("El equipo " + teamId + " tiene " + players + " jugador(es) y no se puede borrar");
    }
}
