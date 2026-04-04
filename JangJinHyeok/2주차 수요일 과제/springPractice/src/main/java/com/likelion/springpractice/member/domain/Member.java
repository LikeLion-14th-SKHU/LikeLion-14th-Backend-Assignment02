package com.likelion.springpractice.member.domain;

import lombok.Builder;
import lombok.Getter;

@Getter //
public class Member {

    private Long id;
    private String name;
    private int age;

    @Builder // 없으면 그냥 객체 생성인데 멤버를ㄹ 써야지 가독성 좋고 순서 무관하게 사용 가능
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