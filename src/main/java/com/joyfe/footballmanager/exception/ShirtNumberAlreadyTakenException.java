package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// dos jugadores del mismo equipo no pueden llevar el mismo dorsal
@ResponseStatus(HttpStatus.CONFLICT)
public class ShirtNumberAlreadyTakenException extends FootballManagerException {

    public ShirtNumberAlreadyTakenException(int shirtNumber, Long teamId) {
        super("El dorsal " + shirtNumber + " ya está ocupado en el equipo " + teamId);
    }
}
