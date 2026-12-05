package com.joyfe.footballmanager.dto;

import com.joyfe.footballmanager.model.LoanStatus;

// Cuerpo del PATCH: {"status": "RETURNED"} (diseño de 03.02)
public record LoanStatusChange(LoanStatus status) {
}
