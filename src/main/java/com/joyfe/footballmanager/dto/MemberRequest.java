package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.MembershipType;

// Alta de socio: el id no viene en la petición, lo asigna el servidor.
public record MemberRequest(String name, String email, MembershipType type) {
}
