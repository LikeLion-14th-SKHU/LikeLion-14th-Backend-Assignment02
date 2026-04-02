package com.example.springpractice.member.domain.repository;

import com.example.springpractice.member.domain.Member;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class MemberRepository {
    private static Map<Long, Member> database = new HashMap<>();

    public void save(Member member){
        database.put(member.getId(), member);
    }

    public Member findById(Long id){
        return database.get(id);
    }

    public List<Member> findAll(){
        return database.values().stream().toList();
    }

    public void updateById(Long id, Member member){
        database.put(id, member);
    }

    public void deleteById(Long id){
        database.remove(id);
    }
}
