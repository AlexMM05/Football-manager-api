package com.joyfe.footballmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// La lanza el servicio cuando los datos de un jugador no cumplen las reglas
// (dorsal fuera de 1-99, edad fuera de 16-50, sin equipo...). Spring responde con un 400.
// Recibe el mensaje porque sirve para varias reglas distintas.
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidPlayerDataException extends FootballManagerException {

    public InvalidPlayerDataException(String message) {
        super(message);
    }
}
