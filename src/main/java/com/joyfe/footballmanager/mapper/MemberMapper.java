package com.joyfe.footballmanager.mapper;

import com.joyfe.footballmanager.dto.MemberRequest;
import com.joyfe.footballmanager.dto.MemberResponse;
import com.joyfe.footballmanager.dto.MemberSummaryResponse;
import com.joyfe.footballmanager.model.Member;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {

    // El id no viene en la petición: lo recibe aparte
    public Member toEntity(String id, MemberRequest request) {
        return new Member(id, request.name(), request.email(), request.type());
    }

    public MemberResponse toResponse(Member member) {
        return new MemberResponse(member.id(), member.name(), member.email(), member.type());
    }

    public MemberSummaryResponse toSummary(Member member) {
        return new MemberSummaryResponse(member.id(), member.name());
    }
}
