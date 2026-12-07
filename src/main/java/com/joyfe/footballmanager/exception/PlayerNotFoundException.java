package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// La lanza el servicio cuando se pide o se borra un jugador que no existe. Spring responde con un 404.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class PlayerNotFoundException extends FootballManagerException {

    public PlayerNotFoundException(Long id) {
        super("No existe ningún jugador con id " + id);
    }
}
