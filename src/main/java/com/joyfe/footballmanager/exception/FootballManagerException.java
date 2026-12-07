package com.joyfe.footballmanager.exception;

// Excepción base del dominio de la API. Es unchecked (hereda de RuntimeException),
// así que no obliga a poner throws en los métodos. Todas nuestras excepciones heredan de ella.
public abstract class FootballManagerException extends RuntimeException {

    protected FootballManagerException(String message) {
        super(message);
    }
}
