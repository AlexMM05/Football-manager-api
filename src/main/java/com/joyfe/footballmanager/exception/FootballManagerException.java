package com.joyfe.footballmanager.exception;

// Clase padre de mis excepciones. Hereda de RuntimeException para no tener que poner throws.
public abstract class FootballManagerException extends RuntimeException {

    protected FootballManagerException(String message) {
        super(message);
    }
}
