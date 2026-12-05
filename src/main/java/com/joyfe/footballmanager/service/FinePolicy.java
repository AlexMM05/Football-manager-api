package com.joyfe.footballmanager.service;

import com.joyfe.footballmanager.model.MembershipType;

// Cómo se calcula la multa por devolver tarde. Hay dos políticas.
public interface FinePolicy {

    int fineCents(MembershipType type, long daysLate);
}
