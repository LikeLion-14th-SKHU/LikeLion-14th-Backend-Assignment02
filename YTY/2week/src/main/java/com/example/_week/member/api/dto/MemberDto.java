package com.example._week.member.api.dto;

import lombok.Builder;

@Builder
public record MemberDto(
        Long id,
        String name,
        int age
) {

}
