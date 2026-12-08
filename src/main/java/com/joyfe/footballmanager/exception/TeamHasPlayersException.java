package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// no dejo borrar un equipo si todavía tiene jugadores
@ResponseStatus(HttpStatus.CONFLICT)
public class TeamHasPlayersException extends FootballManagerException {

    public TeamHasPlayersException(Long teamId, int players) {
        super("El equipo " + teamId + " tiene " + players + " jugador(es) y no se puede borrar");
    }
}
