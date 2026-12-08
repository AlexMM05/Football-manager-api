package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// al crear o editar un equipo con un nombre que ya tiene otro
@ResponseStatus(HttpStatus.CONFLICT)
public class TeamNameAlreadyExistsException extends FootballManagerException {

    public TeamNameAlreadyExistsException(String name) {
        super("Ya existe un equipo con el nombre " + name);
    }
}
