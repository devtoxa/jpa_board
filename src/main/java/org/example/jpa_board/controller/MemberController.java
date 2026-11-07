package org.example.jpa_board.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.jpa_board.entity.User;
import org.example.jpa_board.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;
   //로그인 화면
    @GetMapping("login")
    public  String login(){
        return  "/member/login";
    }
    //로그인
    @PostMapping("login")
    @ResponseBody
    public String login(@RequestBody User user, HttpSession session){
        User findUser = memberService.findById(user.getId());
        if(findUser == null) return "no" ; //회원아님
        if(!user.getPassword().equals(findUser.getPassword())) return "fail";  //비번오류

        session.setAttribute("sMember", findUser);
        return "success";
    }
     //추가화면
    @GetMapping("join")
    public  String join(){
        return "/member/join";
    }
    //추가
    @PostMapping("join")
    @ResponseBody
    public String join(@RequestBody User user){
       User user1 =  memberService.join(user);
       if(user1 !=null)   return "success";
       else  return "fail";
    }

}
