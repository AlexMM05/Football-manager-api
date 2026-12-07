package com.joyfe.footballmanager.controller;

import com.joyfe.footballmanager.dto.PlayerResponse;
import com.joyfe.footballmanager.dto.TeamRequest;
import com.joyfe.footballmanager.dto.TeamResponse;
import com.joyfe.footballmanager.service.PlayerService;
import com.joyfe.footballmanager.service.TeamService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

// Solo HTTP: lee la petición, llama al servicio y construye la respuesta.
// No conoce los repositorios ni los mappers: todo pasa por los servicios.
// Un controller puede usar varios servicios: el subrecurso /teams/{id}/players lo resuelve PlayerService.
@RestController
@RequestMapping("/api/v1/teams")
public class TeamController {

    private final TeamService teamService;
    private final PlayerService playerService;

    public TeamController(TeamService teamService, PlayerService playerService) {
        this.teamService = teamService;
        this.playerService = playerService;
    }

    // 1. GET /api/v1/teams → 200 (si no hay equipos, [] y 200)
    @GetMapping
    public List<TeamResponse> findAll() {
        return teamService.findAll();
    }

    // 2. GET /api/v1/teams/{id} → 200, o 404 si el servicio lanza TeamNotFoundException
    @GetMapping("/{id}")
    public TeamResponse findById(@PathVariable Long id) {
        return teamService.findById(id);
    }

    // 3. POST /api/v1/teams → 201 Created + cabecera Location con la URL del equipo nuevo, o 409
    @PostMapping
    public ResponseEntity<TeamResponse> create(@RequestBody TeamRequest request) {
        TeamResponse created = teamService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()   // http://localhost:8080/api/v1/teams
                .path("/{id}")
                .buildAndExpand(created.id())                              // .../teams/6
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    // 4. PUT /api/v1/teams/{id} → 200, 404 o 409
    @PutMapping("/{id}")
    public TeamResponse replace(@PathVariable Long id, @RequestBody TeamRequest request) {
        return teamService.replace(id, request);
    }

    // 5. DELETE /api/v1/teams/{id} → 204 sin cuerpo, 404, o 409 si tiene jugadores
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        teamService.delete(id);
    }

    // 6. GET /api/v1/teams/{id}/players → 200 (si no tiene jugadores, []), o 404 si el equipo no existe
    @GetMapping("/{id}/players")
    public List<PlayerResponse> players(@PathVariable Long id) {
        return playerService.findByTeam(id);
    }
}
