package com.joyfe.footballmanager.dto;

// No se guarda en ningún sitio, se calcula cada vez que se llama a /stats
public record TeamStatsResponse(Long teamId, String teamName, long totalPlayers, long goalkeepers,
                                long defenders, long midfielders, long forwards, double averageAge) {
}
