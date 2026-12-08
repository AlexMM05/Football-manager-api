package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Team;

import java.util.Optional;

public interface TeamRepository extends Repository<Team, Long> {

    Long nextId();

    // para comprobar que no se repite el nombre (409)
    Optional<Team> findByName(String name);
}
