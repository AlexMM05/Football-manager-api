package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class TeamNotFoundException extends FootballManagerException {

    public TeamNotFoundException(Long id) {
        super("No existe ningún equipo con id " + id);
    }
}
