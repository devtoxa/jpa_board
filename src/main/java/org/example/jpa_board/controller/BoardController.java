package org.example.jpa_board.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.jpa_board.entity.Board;
import org.example.jpa_board.entity.User;
import org.example.jpa_board.service.BoardService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {
    private  final BoardService boardService;
    //수정화면
    @GetMapping("update/{num}")
    public String update(@PathVariable Long num, Model model){
        Board board = boardService.findById(num);
        model.addAttribute("board",board);
        return "/board/boardUpdate";
    }
    //수정
    @PutMapping("update/{num}")
    @ResponseBody
    public ResponseEntity<Long> update(@PathVariable Long num, @RequestBody Board board){
          board.setNum(num);  //board에 넘어온 값이 title, content 만 있다면
          boardService.update(board);
          return ResponseEntity.ok().body(num);
    }

    //삭제
    @DeleteMapping("delete/{boardNum}")
    @ResponseBody
    public ResponseEntity<Long> delete(@PathVariable("boardNum") Long num){
        boardService.delete(num);
        return ResponseEntity.ok().body(num);

    }
    //상세보기
    @GetMapping("view/{num}")
    public String view(@PathVariable long num, Model model){
       Board board =   boardService.findById(num);
       model.addAttribute("board",board);
       return "/board/boardView";

    }
    //전체보기(페이징 + 검색) ===> 페이징정보 + 데이터(Board 정보)
    @GetMapping("list")
    public String list(Model model,
                       @PageableDefault(size = 5, sort = "num", direction = Sort.Direction.DESC) Pageable pageable,
                       @RequestParam(required = false, defaultValue = "title") String field,
                       @RequestParam(required = false, defaultValue = "") String word){
        Page<Board> boards = boardService.findAll(field, word,pageable);
        long count = boardService.count(field, word);
        model.addAttribute("boardList",boards);
        model.addAttribute("count",count);
        model.addAttribute("field",field);
        model.addAttribute("word",word);
        return "/board/boardList";
    }


    //전체보기(페이징) ===> 페이징정보 + 데이터(Board 정보)
//    @GetMapping("list")
//    public  String list(Model model,
//                        @PageableDefault(size = 5, sort = "num",
//                         direction = Sort.Direction.DESC) Pageable pageable){
//         Page<Board> boards =  boardService.findAll(pageable);
//         model.addAttribute("boardList",boards);
//         model.addAttribute("count", boardService.count());
//        return "/board/boardList";
//    }
    //전체보기(기본)
//    @GetMapping("list")
//    public  String list(Model model){
//        List<Board> boards =boardService.findAll();
//        long count = boardService.count();
//        model.addAttribute("count", count);
//        model.addAttribute("boardList",boards);
//        return "/board/boardList";
//    }
    //글쓰기 화면
    @GetMapping("insert")
    public  String insert(HttpSession session){
        if(session.getAttribute("sMember")==null){
            return "/member/login";
        }
        return "/board/boardInsert";
    }
    //글추가
    @PostMapping("insert")
    @ResponseBody
    public ResponseEntity<Void> insert(@RequestBody Board board, HttpSession session){
        board.setUser((User)session.getAttribute("sMember"));
        boardService.save(board);
        return ResponseEntity.ok().build();
    }

}
