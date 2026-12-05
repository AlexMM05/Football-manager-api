package com.joyfe.footballmanager.dto;

// Petición de préstamo: qué libro y para qué socio.
public record LoanRequest(String isbn, String memberId) {
}
