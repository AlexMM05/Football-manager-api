package com.joyfe.footballmanager.controller;

import com.joyfe.footballmanager.dto.PlayerRequest;
import com.joyfe.footballmanager.dto.PlayerResponse;
import com.joyfe.footballmanager.model.Position;
import com.joyfe.footballmanager.service.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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

// Solo HTTP. Todo lo demás lo hace PlayerService.
@RestController
@RequestMapping("/api/v1/players")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    // 7. GET /api/v1/players?position=FORWARD → 200. El filtro es opcional: sin él, salen todos.
    // Spring convierte el texto "FORWARD" en Position.FORWARD (si no existe, responde 400 él solo).
    @GetMapping
    public List<PlayerResponse> findAll(@RequestParam(required = false) Position position) {
        return playerService.findAll(position);
    }

    // 8. GET /api/v1/players/{id} → 200 o 404
    @GetMapping("/{id}")
    public PlayerResponse findById(@PathVariable Long id) {
        return playerService.findById(id);
    }

    // 9. POST /api/v1/players → 201 + Location, 400, 404 o 409. El teamId va en el cuerpo.
    @PostMapping
    public ResponseEntity<PlayerResponse> create(@RequestBody PlayerRequest request) {
        PlayerResponse created = playerService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    // 10. DELETE /api/v1/players/{id} → 204 o 404
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        playerService.delete(id);
    }
}
