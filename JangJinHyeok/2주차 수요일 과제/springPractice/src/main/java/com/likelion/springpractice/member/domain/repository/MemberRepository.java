package com.likelion.springpractice.member.domain.repository;

import com.likelion.springpractice.member.domain.Member;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class MemberRepository {

    private static Map<Long, Member> database = new HashMap<>();

    //멤버 저장(Post)
    public void save(Member member){
        database.put(member.getId(), member);
    }

    //멤버 조회(GET, id)
    public Member findById(Long id){
        return database.get(id);
    }

    //멤버 리스트 조회(GET, list)
    public List<Member> findAll(){
        return database.values().stream().toList();
    }

    //멤버 업데이트(PATCH)
    public void updateById(Long id, Member member){
        database.put(id, member);
    }

    //멤버 삭제(DELETE)
    public void deleteById(Long id){
        database.remove(id);
    }
}