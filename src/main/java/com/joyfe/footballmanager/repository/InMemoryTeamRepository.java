package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Team;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Equipos guardados en memoria (se pierden al reiniciar).
// ConcurrentHashMap y AtomicLong porque pueden llegar varias peticiones a la vez.
@Repository
public class InMemoryTeamRepository implements TeamRepository {

    private final Map<Long, Team> teams = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    // incrementAndGet suma y devuelve en un solo paso, así no salen ids repetidos
    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    // vale para crear y para el PUT (si el id ya existe, lo sustituye)
    @Override
    public Team save(Team team) {
        teams.put(team.id(), team);
        return team;
    }

    @Override
    public Optional<Team> findById(Long id) {
        return Optional.ofNullable(teams.get(id));
    }

    // el map no guarda orden, por eso ordeno por id
    @Override
    public List<Team> findAll() {
        return teams.values().stream()
                .sorted(Comparator.comparing(Team::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return teams.remove(id) != null;
    }

    @Override
    public int count() {
        return teams.size();
    }

    // ignoro mayúsculas para que "real madrid" cuente como repetido
    @Override
    public Optional<Team> findByName(String name) {
        return teams.values().stream()
                .filter(team -> team.name().equalsIgnoreCase(name))
                .findFirst();
    }
}
