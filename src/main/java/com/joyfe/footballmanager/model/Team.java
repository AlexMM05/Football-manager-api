package com.joyfe.footballmanager.model;

// Recurso principal: un club de fútbol.
// Record: inmutable, con constructor, accesores (name(), city()...), equals, hashCode y toString generados.
// Cumple el enunciado: texto (name, city, stadium), número (foundedYear), enum (league) y boolean (professional).
// Las reglas del negocio (nombre repetido, etc.) no van aquí, sino en TeamService.
public record Team(Long id, String name, String city, String stadium, int foundedYear,
                   League league, boolean professional) {
}
