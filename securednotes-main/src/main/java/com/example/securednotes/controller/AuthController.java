package com.example.securednotes.controller;

import com.example.securednotes.dto.RegisterRequest;
import com.example.securednotes.repository.UserRepository;
import com.example.securednotes.dto.LoginRequest;
import com.example.securednotes.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    /* ---------- register ---------- */
    @GetMapping("/register")
    public String registerPage(Model m) {
        m.addAttribute("registerRequest", new RegisterRequest());
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(@ModelAttribute @Valid RegisterRequest req, Model m) {
        String res = userService.register(req);             // does BCrypt encode
        if ("User registered successfully".equals(res)) {
            return "redirect:/login";
        }
        m.addAttribute("registerRequest", req);
        m.addAttribute("error", res);
        return "register";
    }

    /* ---------- login ---------- */
    @GetMapping("/login")
    public String loginPage(Model m) {
        // Spring Security expects fields named "username" & "password" in form, so DTO is optional
        m.addAttribute("loginRequest", new LoginRequest());
        return "login";
    }

    // No POST /login here – Spring handles it automatically via formLogin().
    // Login failure will redirect back to /login?error
}
