package com.example.demo.controller;

import com.example.demo.model.Admin;
import com.example.demo.model.Author;
import com.example.demo.model.User;
import com.example.demo.repository.AdminRepository;
import com.example.demo.repository.AuthorRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class SignupController {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/author-signup.html")
    public String showAuthorSignupForm() {
        return "redirect:/signup.html";  // Shared form
    }

    @GetMapping("/admin-signup.html")
    public String showAdminSignupForm() {
        return "redirect:/signup.html";  // Shared form
    }

    @GetMapping("/reader-signup.html")
    public String showReaderSignupForm() {
        return "redirect:/signup.html";  // Shared form
    }

    @PostMapping("/signup")
    public String registerUser(@RequestParam String username,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam(required = false) String bio,
                               @RequestParam String role) {
        if ("ADMIN".equalsIgnoreCase(role)) {
            Admin admin = new Admin();
            admin.setUsername(username);
            admin.setEmail(email);
            admin.setPassword(password);
            admin.setRole("ADMIN");
            adminRepository.save(admin);
            return "redirect:/admin-login.html?signup=success";

        } else if ("READER".equalsIgnoreCase(role)) {
            User reader = new User();
            reader.setUsername(username);
            reader.setEmail(email);
            reader.setPassword(password);
            userRepository.save(reader);
            return "redirect:/reader-login.html?signup=success";

        } else {
            Author author = new Author();
            author.setUsername(username);
            author.setEmail(email);
            author.setPassword(password);
            author.setBio(bio);
            author.setRole("AUTHOR");
            authorRepository.save(author);
            return "redirect:/author-login.html?signup=success";
        }
    }
}
