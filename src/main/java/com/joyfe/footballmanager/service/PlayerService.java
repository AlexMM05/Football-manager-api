package com.joyfe.footballmanager.service;

import com.joyfe.footballmanager.dto.PlayerRequest;
import com.joyfe.footballmanager.dto.PlayerResponse;
import com.joyfe.footballmanager.dto.PlayerStatusChange;
import com.joyfe.footballmanager.exception.InvalidPlayerDataException;
import com.joyfe.footballmanager.exception.PlayerNotFoundException;
import com.joyfe.footballmanager.exception.ShirtNumberAlreadyTakenException;
import com.joyfe.footballmanager.exception.TeamNotFoundException;
import com.joyfe.footballmanager.mapper.PlayerMapper;
import com.joyfe.footballmanager.model.Player;
import com.joyfe.footballmanager.model.Position;
import com.joyfe.footballmanager.model.Team;
import com.joyfe.footballmanager.repository.PlayerRepository;
import com.joyfe.footballmanager.repository.TeamRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Reglas de los jugadores. Uso también el repositorio de equipos
// para comprobar que el equipo existe y sacar su nombre.
@Service
public class PlayerService {

    private static final Logger log = LoggerFactory.getLogger(PlayerService.class);

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(PlayerRepository playerRepository, TeamRepository teamRepository,
                         PlayerMapper playerMapper) {
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
        this.playerMapper = playerMapper;
    }

    // si position es null devuelvo todos
    public List<PlayerResponse> findAll(Position position) {
        return playerRepository.findAll().stream()
                .filter(player -> position == null || player.position() == position)
                .map(this::toResponse)
                .toList();
    }

    public PlayerResponse findById(Long id) {
        return toResponse(getPlayer(id));
    }

    public List<PlayerResponse> findByTeam(Long teamId) {
        Team team = getTeam(teamId);
        return playerRepository.findByTeamId(teamId).stream()
                .map(player -> playerMapper.toResponse(player, team.name()))
                .toList();
    }

    public PlayerResponse create(PlayerRequest request) {
        // primero los 400, luego el 404 del equipo y por último el 409 del dorsal
        if (request.teamId() == null) {
            throw new InvalidPlayerDataException("El jugador necesita un teamId");
        }
        if (request.shirtNumber() < 1 || request.shirtNumber() > 99) {
            throw new InvalidPlayerDataException("El dorsal debe estar entre 1 y 99, y es " + request.shirtNumber());
        }
        if (request.age() < 16 || request.age() > 50) {
            throw new InvalidPlayerDataException("La edad debe estar entre 16 y 50, y es " + request.age());
        }
        Team team = getTeam(request.teamId());
        boolean shirtTaken = playerRepository.findByTeamId(team.id()).stream()
                .anyMatch(player -> player.shirtNumber() == request.shirtNumber());
        if (shirtTaken) {
            throw new ShirtNumberAlreadyTakenException(request.shirtNumber(), team.id());
        }
        Player saved = playerRepository.save(playerMapper.toEntity(playerRepository.nextId(), request));
        log.info("Alta de jugador: {}", saved);
        return playerMapper.toResponse(saved, team.name());
    }

    // PATCH: solo cambia el estado, lo demás se queda igual
    public PlayerResponse changeStatus(Long id, PlayerStatusChange change) {
        Player player = getPlayer(id);
        if (change.status() == null) {
            throw new InvalidPlayerDataException("Hay que indicar el nuevo estado (status)");
        }
        Player saved = playerRepository.save(player.withStatus(change.status()));
        log.info("Jugador {} cambia de estado: {} -> {}", id, player.status(), saved.status());
        return toResponse(saved);
    }

    public void delete(Long id) {
        getPlayer(id);
        playerRepository.deleteById(id);
        log.info("Baja de jugador: {}", id);
    }

    private Player getPlayer(Long id) {
        return playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException(id));
    }

    private Team getTeam(Long teamId) {
        return teamRepository.findById(teamId)
                .orElseThrow(() -> new TeamNotFoundException(teamId));
    }

    private PlayerResponse toResponse(Player player) {
        return playerMapper.toResponse(player, getTeam(player.teamId()).name());
    }
}
