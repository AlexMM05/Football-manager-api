package com.joyfe.footballmanager.controller;

import com.joyfe.footballmanager.dto.PlayerRequest;
import com.joyfe.footballmanager.dto.PlayerResponse;
import com.joyfe.footballmanager.dto.PlayerStatusChange;
import com.joyfe.footballmanager.model.Position;
import com.joyfe.footballmanager.service.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/players")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    // el filtro es opcional, sin él salen todos
    @GetMapping
    public List<PlayerResponse> findAll(@RequestParam(required = false) Position position) {
        return playerService.findAll(position);
    }

    @GetMapping("/{id}")
    public PlayerResponse findById(@PathVariable Long id) {
        return playerService.findById(id);
    }

    @PostMapping
    public ResponseEntity<PlayerResponse> create(@RequestBody PlayerRequest request) {
        PlayerResponse created = playerService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    // PATCH porque solo cambio un campo, no el jugador entero
    @PatchMapping("/{id}")
    public PlayerResponse changeStatus(@PathVariable Long id, @RequestBody PlayerStatusChange change) {
        return playerService.changeStatus(id, change);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        playerService.delete(id);
    }
}
