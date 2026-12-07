package com.joyfe.footballmanager.service;

import com.joyfe.footballmanager.dto.PlayerRequest;
import com.joyfe.footballmanager.dto.PlayerResponse;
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

// Las reglas del negocio de los jugadores. Usa dos repositorios: el de jugadores
// y el de equipos, para comprobar que el equipo existe y para añadir su nombre a la respuesta.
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

    // Filtro opcional: si position es null, salen todos
    public List<PlayerResponse> findAll(Position position) {
        return playerRepository.findAll().stream()
                .filter(player -> position == null || player.position() == position)
                .map(this::toResponse)
                .toList();
    }

    public PlayerResponse findById(Long id) {
        return toResponse(getPlayer(id));
    }

    // GET /teams/{id}/players: 404 si el equipo no existe; si existe y no tiene jugadores, []
    public List<PlayerResponse> findByTeam(Long teamId) {
        Team team = getTeam(teamId);
        return playerRepository.findByTeamId(teamId).stream()
                .map(player -> playerMapper.toResponse(player, team.name()))
                .toList();
    }

    public PlayerResponse create(PlayerRequest request) {
        // 1. Reglas sobre los datos de la petición → 400
        if (request.teamId() == null) {
            throw new InvalidPlayerDataException("El jugador necesita un teamId");
        }
        if (request.shirtNumber() < 1 || request.shirtNumber() > 99) {
            throw new InvalidPlayerDataException("El dorsal debe estar entre 1 y 99, y es " + request.shirtNumber());
        }
        if (request.age() < 16 || request.age() > 50) {
            throw new InvalidPlayerDataException("La edad debe estar entre 16 y 50, y es " + request.age());
        }
        // 2. El equipo tiene que existir → 404
        Team team = getTeam(request.teamId());
        // 3. Nadie más del equipo puede llevar ese dorsal → 409
        boolean shirtTaken = playerRepository.findByTeamId(team.id()).stream()
                .anyMatch(player -> player.shirtNumber() == request.shirtNumber());
        if (shirtTaken) {
            throw new ShirtNumberAlreadyTakenException(request.shirtNumber(), team.id());
        }
        Player saved = playerRepository.save(playerMapper.toEntity(playerRepository.nextId(), request));
        log.info("Alta de jugador: {}", saved);
        return playerMapper.toResponse(saved, team.name());
    }

    public void delete(Long id) {
        getPlayer(id);   // 404 si no existe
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

    // Busca el nombre del equipo del jugador para añadirlo a la respuesta
    private PlayerResponse toResponse(Player player) {
        return playerMapper.toResponse(player, getTeam(player.teamId()).name());
    }
}
