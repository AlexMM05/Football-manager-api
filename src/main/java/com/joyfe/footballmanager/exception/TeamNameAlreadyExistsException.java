package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// La lanza el servicio al crear un equipo con un nombre que ya existe,
// o al modificar un equipo poniéndole el nombre de otro. Spring responde con un 409.
@ResponseStatus(HttpStatus.CONFLICT)
public class TeamNameAlreadyExistsException extends FootballManagerException {

    public TeamNameAlreadyExistsException(String name) {
        super("Ya existe un equipo con el nombre " + name);
    }
}
