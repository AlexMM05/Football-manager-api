package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Team;

import java.util.Optional;

// Interfaz específica: hereda las operaciones genéricas de Repository<Team, Long>
// (save, findById, findAll, deleteById, count) y añade las propias de los equipos.
public interface TeamRepository extends Repository<Team, Long> {

    // El repositorio sabe cómo se guardan los equipos, así que también sabe generar ids que no se repitan
    Long nextId();

    // Para la regla del 409: no puede haber dos equipos con el mismo nombre
    Optional<Team> findByName(String name);
}
