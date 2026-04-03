package com.example.springbasicassignment.member.domain;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Member {

    private Long id; //멤버 식별 고유 id
    private String name; //멤버 이름
    private int age; //멤버 나이

    @Builder
    public Member(Long id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void update(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
