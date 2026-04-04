package com.likelion.springpractice.member.application;
import com.likelion.springpractice.member.api.dto.MemberDto;
import com.likelion.springpractice.member.domain.Member;
import com.likelion.springpractice.member.domain.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    private static Long sequence = 0L;

    //멤버 저장(POST)
    public void saveMember(MemberDto memberDto){
        Member member = Member.builder()
                .id(++sequence)
                .name(memberDto.name())
                .age(memberDto.age())
                .build();
        memberRepository.save(member);
    }

    //멤버 조회(GET, id)
    public MemberDto findMemberById(Long id){
        Member member = memberRepository.findById(id);
        if (member == null) {
            throw new IllegalArgumentException("해당하는 멤버없습니다. id = " + id);
        }
        return toMemberDto(member);
    }

    //멤버 조회(GET, list)
    public List<MemberDto> findAllMember(){
        return memberRepository.findAll().stream().map(this::toMemberDto).toList();
    }

    //멤버 업데이트(PATCH)
    public MemberDto updateMemberById(Long id, MemberDto memberDto){
        Member member = memberRepository.findById(id);
        member.update(memberDto.name(), memberDto.age());
        return toMemberDto(member);
    }

    //멤버 삭제(DELETE)
    public void deleteMemberById(Long id){
        memberRepository.deleteById(id);
    }

    private MemberDto toMemberDto(Member member){
        return MemberDto.builder()
                .id(member.getId())
                .name(member.getName())
                .age(member.getAge())
                .build();
    }
}