package com.InventorySystem.userManagement.controller;

import com.InventorySystem.userManagement.entity.User;
import com.InventorySystem.userManagement.entity.UserRole;
import com.InventorySystem.userManagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Controller
@RequiredArgsConstructor
public class PublicAuthController {

    private final UserService users;

    // ----- Signup -----
    @GetMapping("/signup")
    public String signupForm(Model model){
        User u = new User();
        u.setRole(UserRole.STAFF);
        u.setActive(true);
        model.addAttribute("user", u);
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@Valid @ModelAttribute("user") User user, BindingResult br, Model model){
        if (br.hasErrors()) return "signup";
        try {
            users.createPublicUser(user);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "signup";
        }
        return "redirect:/login?registered";
    }

    // ----- Forgot / Reset Password -----
    @GetMapping("/reset-password")
    public String resetPasswordForm(){
        return "reset-password";
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String email, @RequestParam String newPassword, Model model){
        try {
            users.resetPasswordByEmail(email, newPassword);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "reset-password";
        }
        return "redirect:/login?passwordReset";
    }
}




