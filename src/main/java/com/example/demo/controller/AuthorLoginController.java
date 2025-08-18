package com.example.demo.controller;

import com.example.demo.model.Author;
import com.example.demo.repository.AuthorRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/author")
public class AuthorLoginController {

    @Autowired
    private AuthorRepository authorRepository;

    @GetMapping("/login")
    public String showLoginPage() {
        return "redirect:/author-login.html";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               HttpSession session) {
        Author author = authorRepository.findByUsernameAndPassword(username, password);

        if (author != null) {
            session.setAttribute("authorId", author.getId());
            return "redirect:/author-dashboard.html"; // SUCCESS: Go to dashboard
        } else {
            return "redirect:/author-login.html?error=true"; // FAIL: Back to login page with error
        }
    }
}
