package kr.hatchery.api.auth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    
    @GetMapping("/auth/login")
    public String login(@RequestParam(name = "email") String email, 
                       @RequestParam(name = "password") String password) {
        System.out.println("👀이메일: " + email);
        System.out.println("✔비밀번호: " + password);
        return "auth/login";
    }
}
