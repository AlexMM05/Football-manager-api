package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Player;

import java.util.List;

public interface PlayerRepository extends Repository<Player, Long> {

    Long nextId();

    List<Player> findByTeamId(Long teamId);
}
