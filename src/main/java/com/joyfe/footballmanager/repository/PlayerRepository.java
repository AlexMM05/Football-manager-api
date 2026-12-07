package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Player;

import java.util.List;

// Interfaz específica: hereda las operaciones genéricas de Repository<Player, Long> y añade las propias.
public interface PlayerRepository extends Repository<Player, Long> {

    Long nextId();

    // Los jugadores de un equipo: para GET /teams/{id}/players, para el dorsal repetido
    // y para no borrar un equipo que todavía tiene jugadores
    List<Player> findByTeamId(Long teamId);
}
