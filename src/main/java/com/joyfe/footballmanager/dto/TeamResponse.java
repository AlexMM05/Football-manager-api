package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.League;

// Lo que el cliente ve de un equipo: es el contrato del API.
// Por ahora tiene los mismos campos que el modelo, pero son clases distintas:
// si mañana el modelo cambia, la respuesta del API no tiene por qué cambiar.
public record TeamResponse(Long id, String name, String city, String stadium, int foundedYear,
                           League league, boolean professional) {
}
