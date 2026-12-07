package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// La lanza el servicio cuando se pide, modifica o borra un equipo que no existe.
// @ResponseStatus: si esta excepción sale de un controller, Spring responde con un 404.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class TeamNotFoundException extends FootballManagerException {

    public TeamNotFoundException(Long id) {
        super("No existe ningún equipo con id " + id);
    }
}
