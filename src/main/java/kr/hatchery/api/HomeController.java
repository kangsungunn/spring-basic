package kr.hatchery.api;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {

    @GetMapping("/auth/login.go")
    public String login() {
       
        return "auth/login";
    }

    @GetMapping("/auth/register.go")
    public String register() {
        return "auth/register";
    }

    @GetMapping("/calculator/plus.go")
    public String plus() {
        return "calculator/plus";
    }   

    @GetMapping("/calculator/minus.go")
    public String minus() {
        return "calculator/minus";
    }
    @GetMapping("/calculator/multiply.go")
    public String multiply() {
        return "calculator/multiply";
    }   

    @GetMapping("/calculator/divide.go")
    public String divide() {
        return "calculator/divide";
    }

}
