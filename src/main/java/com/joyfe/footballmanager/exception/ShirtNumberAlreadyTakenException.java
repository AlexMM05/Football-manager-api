package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// La lanza el servicio cuando otro jugador del mismo equipo ya lleva ese dorsal. Spring responde con un 409.
@ResponseStatus(HttpStatus.CONFLICT)
public class ShirtNumberAlreadyTakenException extends FootballManagerException {

    public ShirtNumberAlreadyTakenException(int shirtNumber, Long teamId) {
        super("El dorsal " + shirtNumber + " ya está ocupado en el equipo " + teamId);
    }
}
