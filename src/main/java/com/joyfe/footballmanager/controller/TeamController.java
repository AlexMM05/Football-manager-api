package com.joyfe.footballmanager.controller;

import com.joyfe.footballmanager.dto.PlayerResponse;
import com.joyfe.footballmanager.dto.TeamRequest;
import com.joyfe.footballmanager.dto.TeamResponse;
import com.joyfe.footballmanager.dto.TeamStatsResponse;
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

// El controller solo se encarga de la parte HTTP, la lógica está en los servicios
@RestController
@RequestMapping("/api/v1/teams")
public class TeamController {

    private final TeamService teamService;
    private final PlayerService playerService;   // para /teams/{id}/players

    public TeamController(TeamService teamService, PlayerService playerService) {
        this.teamService = teamService;
        this.playerService = playerService;
    }

    @GetMapping
    public List<TeamResponse> findAll() {
        return teamService.findAll();
    }

    @GetMapping("/{id}")
    public TeamResponse findById(@PathVariable Long id) {
        return teamService.findById(id);
    }

    // 201 + cabecera Location con la URL del equipo creado
    @PostMapping
    public ResponseEntity<TeamResponse> create(@RequestBody TeamRequest request) {
        TeamResponse created = teamService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public TeamResponse replace(@PathVariable Long id, @RequestBody TeamRequest request) {
        return teamService.replace(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        teamService.delete(id);
    }

    @GetMapping("/{id}/players")
    public List<PlayerResponse> players(@PathVariable Long id) {
        return playerService.findByTeam(id);
    }

    @GetMapping("/{id}/stats")
    public TeamStatsResponse stats(@PathVariable Long id) {
        return teamService.stats(id);
    }
}
