package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.MembershipType;

public record MemberResponse(String id, String name, String email, MembershipType type) {
}
