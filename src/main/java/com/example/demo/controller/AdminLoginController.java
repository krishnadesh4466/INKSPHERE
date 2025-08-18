package com.example.demo.controller;

import com.example.demo.model.Admin;
import com.example.demo.repository.AdminRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminLoginController {

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session) {
        Admin admin = adminRepository.findByUsernameAndPassword(username, password);

        if (admin != null) {
            session.setAttribute("adminId", admin.getId());
            return "redirect:/admin-dashboard.html";
        } else {
            return "redirect:/admin-login.html?error=true";
        }
    }
}
