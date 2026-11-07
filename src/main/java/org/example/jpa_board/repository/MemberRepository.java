package org.example.jpa_board.repository;

import org.example.jpa_board.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends
        JpaRepository<User,Long> {
}
