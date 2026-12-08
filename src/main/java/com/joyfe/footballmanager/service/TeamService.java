package com.joyfe.footballmanager.service;

import com.joyfe.footballmanager.dto.TeamRequest;
import com.joyfe.footballmanager.dto.TeamResponse;
import com.joyfe.footballmanager.dto.TeamStatsResponse;
import com.joyfe.footballmanager.exception.TeamHasPlayersException;
import com.joyfe.footballmanager.exception.TeamNameAlreadyExistsException;
import com.joyfe.footballmanager.exception.TeamNotFoundException;
import com.joyfe.footballmanager.mapper.TeamMapper;
import com.joyfe.footballmanager.model.Player;
import com.joyfe.footballmanager.model.Position;
import com.joyfe.footballmanager.model.Team;
import com.joyfe.footballmanager.repository.PlayerRepository;
import com.joyfe.footballmanager.repository.TeamRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Aquí van las reglas de los equipos. No sabe nada de HTTP,
// si algo falla lanza una excepción y esta ya lleva su código (404, 409...).
@Service
public class TeamService {

    private static final Logger log = LoggerFactory.getLogger(TeamService.class);

    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;   // lo necesito para el borrado y las stats
    private final TeamMapper teamMapper;

    public TeamService(TeamRepository teamRepository, PlayerRepository playerRepository,
                       TeamMapper teamMapper) {
        this.teamRepository = teamRepository;
        this.playerRepository = playerRepository;
        this.teamMapper = teamMapper;
    }

    public List<TeamResponse> findAll() {
        return teamRepository.findAll().stream()
                .map(teamMapper::toResponse)
                .toList();
    }

    public TeamResponse findById(Long id) {
        return teamMapper.toResponse(getTeam(id));
    }

    public TeamResponse create(TeamRequest request) {
        if (teamRepository.findByName(request.name()).isPresent()) {
            throw new TeamNameAlreadyExistsException(request.name());
        }
        Team saved = teamRepository.save(teamMapper.toEntity(teamRepository.nextId(), request));
        log.info("Alta de equipo: {}", saved);
        return teamMapper.toResponse(saved);
    }

    public TeamResponse replace(Long id, TeamRequest request) {
        getTeam(id);
        // si el nombre es el suyo no pasa nada, solo da 409 si es de otro equipo
        teamRepository.findByName(request.name())
                .filter(other -> !other.id().equals(id))
                .ifPresent(other -> {
                    throw new TeamNameAlreadyExistsException(request.name());
                });
        Team saved = teamRepository.save(teamMapper.toEntity(id, request));
        log.info("Equipo modificado: {}", saved);
        return teamMapper.toResponse(saved);
    }

    public void delete(Long id) {
        getTeam(id);
        int players = playerRepository.findByTeamId(id).size();
        if (players > 0) {
            throw new TeamHasPlayersException(id, players);
        }
        teamRepository.deleteById(id);
        log.info("Baja de equipo: {}", id);
    }

    // Estadísticas del equipo hechas con streams
    public TeamStatsResponse stats(Long id) {
        Team team = getTeam(id);
        List<Player> players = playerRepository.findByTeamId(id);

        // si no hay jugadores average() viene vacío, por eso el orElse(0)
        double averageAge = players.stream()
                .mapToInt(Player::age)
                .average()
                .orElse(0);
        averageAge = Math.round(averageAge * 10) / 10.0;   // redondeo a 1 decimal

        return new TeamStatsResponse(
                team.id(),
                team.name(),
                players.size(),
                countByPosition(players, Position.GOALKEEPER),
                countByPosition(players, Position.DEFENDER),
                countByPosition(players, Position.MIDFIELDER),
                countByPosition(players, Position.FORWARD),
                averageAge);
    }

    private long countByPosition(List<Player> players, Position position) {
        return players.stream()
                .filter(player -> player.position() == position)
                .count();
    }

    // la uso en varios métodos: si no existe el equipo lanza el 404
    private Team getTeam(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new TeamNotFoundException(id));
    }
}
