package org.example.jpa_board.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.jpa_board.entity.Board;
import org.example.jpa_board.repository.BoardRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardRepository boardRepository;
    public void save(Board board) {
        boardRepository.save(board);
    }

    // 전체보기 (페이징+검색)
    public Page<Board> findAll(String field, String word,Pageable pageable) {
        Page<Board> boards = boardRepository.findAll(pageable);
        if(field.equals("title")){
            boards = boardRepository.findByTitleContaining(word, pageable);
        }else if(field.equals("content")){
            boards = boardRepository.findByContentContaining(word, pageable);
        }
        return  boards;
    }

    //전체보기 (페이징)
//    public Page<Board> findAll(Pageable pageable) {
//        return  boardRepository.findAll(pageable);
//    }

//전체보기 (기본)
//    public List<Board> findAll() {
//        return  boardRepository.findAll();
//    }

    public long count(String field, String word) {
        long count =  boardRepository.count(); //검색 아님
        if(field.equals("title")){
            count = boardRepository.cntTitleSearch(word);
        }else if(field.equals("content")){
            count = boardRepository.cntContentSearch(word);
        }
        return  count;
    }
    public long count() {
        return  boardRepository.count();
    }

    //상세보기
    @Transactional
    public Board findById(long num) {
        Board board = boardRepository.findById(num)
                .orElseThrow(()->new IllegalArgumentException("not found : "+num));
        //조회수 증가
        board.setHitcount(board.getHitcount()+1);
       return board;
    }

    public void delete(long num) {
      boardRepository.deleteById(num);
    }
    @Transactional
    public void update(Board board) {
     //title, content  수정
        Board b = boardRepository.findById(board.getNum()).get();
        b.setTitle(board.getTitle());
        b.setContent(board.getContent());
    }
}
