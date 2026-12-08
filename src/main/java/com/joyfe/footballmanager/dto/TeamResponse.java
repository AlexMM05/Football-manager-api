package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.League;

public record TeamResponse(Long id, String name, String city, String stadium, int foundedYear,
                           League league, boolean professional) {
}
