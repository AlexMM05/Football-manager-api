package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Player;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Implementación en memoria de PlayerRepository, igual que InMemoryTeamRepository:
// ConcurrentHashMap y AtomicLong porque es un único objeto al que acceden muchos hilos a la vez.
@Repository
public class InMemoryPlayerRepository implements PlayerRepository {

    private final Map<Long, Player> players = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Player save(Player player) {
        players.put(player.id(), player);
        return player;
    }

    @Override
    public Optional<Player> findById(Long id) {
        return Optional.ofNullable(players.get(id));
    }

    @Override
    public List<Player> findAll() {
        return players.values().stream()
                .sorted(Comparator.comparing(Player::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return players.remove(id) != null;
    }

    @Override
    public int count() {
        return players.size();
    }

    @Override
    public List<Player> findByTeamId(Long teamId) {
        return findAll().stream()
                .filter(player -> player.teamId().equals(teamId))
                .toList();
    }
}
