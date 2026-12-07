package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.League;

// Cuerpo JSON para crear (POST) o reemplazar (PUT) un equipo.
// El id no viene en la petición: en el POST lo genera el repositorio y en el PUT va en la ruta.
// Jackson crea el record con su constructor: cada campo JSON va al componente del mismo nombre.
public record TeamRequest(String name, String city, String stadium, int foundedYear,
                          League league, boolean professional) {
}
