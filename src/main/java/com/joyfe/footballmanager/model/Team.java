package com.joyfe.footballmanager.model;

// Recurso principal. Lo hago record como Member y Loan del material.
public record Team(Long id, String name, String city, String stadium, int foundedYear,
                   League league, boolean professional) {
}
