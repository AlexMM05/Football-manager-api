package com.joyfe.footballmanager.model;

// Recurso principal. Lo hago record igual que en el material de clase.
public record Team(Long id, String name, String city, String stadium, int foundedYear,
                   League league, boolean professional) {
}
