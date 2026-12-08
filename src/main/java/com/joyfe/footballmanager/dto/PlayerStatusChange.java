package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.PlayerStatus;

// body del PATCH, por ejemplo {"status": "INJURED"}
public record PlayerStatusChange(PlayerStatus status) {
}
