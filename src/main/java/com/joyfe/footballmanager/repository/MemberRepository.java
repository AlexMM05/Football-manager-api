package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Member;

// El repositorio es quien sabe cómo se guardan los socios, así que también sabe generar
// identificadores que no se repitan (con una BD será una secuencia, 09.06).
public interface MemberRepository extends Repository<Member, String> {

    String nextId();
}
