package com.joyfe.footballmanager.service;

import com.joyfe.footballmanager.dto.TeamRequest;
import com.joyfe.footballmanager.dto.TeamResponse;
import com.joyfe.footballmanager.exception.TeamHasPlayersException;
import com.joyfe.footballmanager.exception.TeamNameAlreadyExistsException;
import com.joyfe.footballmanager.exception.TeamNotFoundException;
import com.joyfe.footballmanager.mapper.TeamMapper;
import com.joyfe.footballmanager.model.Team;
import com.joyfe.footballmanager.repository.PlayerRepository;
import com.joyfe.footballmanager.repository.TeamRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Las reglas del negocio de los equipos. Recibe y devuelve DTOs; por dentro trabaja con Team.
// No sabe nada de HTTP: ni ResponseEntity, ni códigos de estado, ni URIs.
// Cuando algo no se cumple, lanza una excepción de dominio y es ella la que lleva el código HTTP.
@Service
public class TeamService {

    private static final Logger log = LoggerFactory.getLogger(TeamService.class);

    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;   // para saber si un equipo tiene jugadores
    private final TeamMapper teamMapper;

    // Inyección por constructor: Spring pasa los repositorios y el mapper al crear el servicio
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
        // 409 si ya hay un equipo con ese nombre
        if (teamRepository.findByName(request.name()).isPresent()) {
            throw new TeamNameAlreadyExistsException(request.name());
        }
        Team saved = teamRepository.save(teamMapper.toEntity(teamRepository.nextId(), request));
        log.info("Alta de equipo: {}", saved);
        return teamMapper.toResponse(saved);
    }

    public TeamResponse replace(Long id, TeamRequest request) {
        getTeam(id);   // 404 si no existe
        // 409 si el nombre lo tiene OTRO equipo (mantener su propio nombre sí está permitido)
        teamRepository.findByName(request.name())
                .filter(other -> !other.id().equals(id))
                .ifPresent(other -> {
                    throw new TeamNameAlreadyExistsException(request.name());
                });
        Team saved = teamRepository.save(teamMapper.toEntity(id, request));   // mismo id: sustituye al anterior
        log.info("Equipo modificado: {}", saved);
        return teamMapper.toResponse(saved);
    }

    public void delete(Long id) {
        getTeam(id);   // 404 si no existe
        // 409 si el equipo todavía tiene jugadores: primero hay que borrarlos
        int players = playerRepository.findByTeamId(id).size();
        if (players > 0) {
            throw new TeamHasPlayersException(id, players);
        }
        teamRepository.deleteById(id);
        log.info("Baja de equipo: {}", id);
    }

    // Busca el equipo o lanza la excepción del 404. La usan varios métodos para no repetir código.
    private Team getTeam(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new TeamNotFoundException(id));
    }
}
