package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// La uso para todos los 400 del jugador (dorsal, edad, sin teamId...), por eso recibe el mensaje
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidPlayerDataException extends FootballManagerException {

    public InvalidPlayerDataException(String message) {
        super(message);
    }
}
