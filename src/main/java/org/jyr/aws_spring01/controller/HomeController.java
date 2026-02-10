package org.jyr.aws_spring01.controller;

import lombok.RequiredArgsConstructor;
import org.jyr.aws_spring01.dto.Member;
import org.jyr.aws_spring01.repository.MemberRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final MemberRepository memberRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/join")
    public String join(Member member) {
        memberRepository.save(member);
        return "redirect:/success";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }

}
