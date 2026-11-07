package org.example.jpa_board.repository;

import org.example.jpa_board.entity.Board;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BoardRepository
   extends JpaRepository<Board,Long> {
    //Query Method : method 이름을 규칙에 맞게 작성하면 sql 문 생성
    Page<Board> findByTitleContaining(String word, Pageable pageable);

    Page<Board> findByContentContaining(String word, Pageable pageable);

    @Query(value = "select count(*) from jpa_board where title like concat('%', :word,'%')", nativeQuery = true)
    public  long cntTitleSearch(@Param("word") String word);
    @Query(value = "select count(*) from jpa_board where content like concat('%',:word,'%')", nativeQuery = true)
    public  long cntContentSearch(@Param("word") String word);

    Board findByNum(Long num);
}
