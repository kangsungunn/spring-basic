package kr.hatchery.api.auth;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/auth/login.html")
    public String loginHtml() {
        return "auth/login";
    }

    @GetMapping("/auth/register.html")
    public String registerHtml() {
        return "auth/register";
    }

    @GetMapping("/calculator/plus")
    public String plus() {
        return "calculator/plus";
    }

    @GetMapping("/calculator/minus")
    public String minus() {
        return "calculator/minus";
    }

    @GetMapping("/calculator/multiply")
    public String multiply() {
        return "calculator/multiply";
    }

    @GetMapping("/calculator/divide")
    public String divide() {
            return "calculator/divide";
    }   
    }