package com.example.demo;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class IndexController {

	
    @GetMapping("/index")
    public String index() {
        return "forward:/index.html";
    }

    @GetMapping("/login")
    public String login() {
        return "forward:/login.html";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/index";
    }
    @GetMapping("/signup")
    public String showSignupPage() {
        
        return "redirect:/signup.html";
    }
}
