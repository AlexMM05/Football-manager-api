package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.League;

// Sin id: en el POST lo genera el repositorio y en el PUT viene en la URL
public record TeamRequest(String name, String city, String stadium, int foundedYear,
                          League league, boolean professional) {
}
