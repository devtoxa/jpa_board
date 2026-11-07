package org.example.jpa_board.service;

import lombok.RequiredArgsConstructor;
import org.example.jpa_board.entity.User;
import org.example.jpa_board.repository.MemberRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    //user 추가
    public User join(User user){
       return  memberRepository.save(user);
    }

    public User findById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("not found :" +id));
    }
}
