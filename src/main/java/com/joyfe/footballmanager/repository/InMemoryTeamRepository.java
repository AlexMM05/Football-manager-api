package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Team;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Implementación en memoria de TeamRepository. El servicio solo conoce la interfaz:
// si mañana usamos una base de datos, se cambia esta clase sin tocar TeamService.
// Spring crea un único objeto (singleton) al que llegan peticiones de muchos hilos a la vez:
// ConcurrentHashMap y AtomicLong son seguros con varios hilos; HashMap y "count() + 1" no.
@Repository
public class InMemoryTeamRepository implements TeamRepository {

    private final Map<Long, Team> teams = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();   // incrementa y lee en un solo paso: 1, 2, 3...
    }

    // Sirve para crear y para reemplazar: si ya hay un equipo con ese id, put lo sustituye
    @Override
    public Team save(Team team) {
        teams.put(team.id(), team);
        return team;
    }

    @Override
    public Optional<Team> findById(Long id) {
        return Optional.ofNullable(teams.get(id));
    }

    // ConcurrentHashMap no guarda el orden de inserción: ordenamos por id para dar siempre el mismo orden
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

    // Sin distinguir mayúsculas: "Real Madrid" y "real madrid" se consideran el mismo nombre
    @Override
    public Optional<Team> findByName(String name) {
        return teams.values().stream()
                .filter(team -> team.name().equalsIgnoreCase(name))
                .findFirst();
    }
}
