package com.InventorySystem.userManagement.controller;

import com.InventorySystem.userManagement.entity.User;
import com.InventorySystem.userManagement.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/users")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class UserController {
    private final UserService users;

    // READ: list
    @GetMapping
    public String list(Model model){
        model.addAttribute("users", users.getAll());
        return "list";           // <--- templates/list.html
    }

    // READ: single (view)
    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model){
        model.addAttribute("user", users.getOrThrow(id));
        return "view";           // <--- templates/view.html
    }

    // CREATE
    @GetMapping("/create")
    public String createForm(Model model){
        model.addAttribute("user", new User());
        return "create";         // <--- templates/create.html
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("user") User user, BindingResult br){
        if (br.hasErrors()) return "create";
        users.create(user);
        return "redirect:/admin/users";
    }

    // UPDATE
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model){
        User u = users.getOrThrow(id);
        u.setPassword(""); // keep blank so unchanged unless admin types new
        model.addAttribute("user", u);
        return "edit";           // <--- templates/edit.html
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("user") User form, BindingResult br){
        if (br.hasErrors()) return "edit";
        users.update(id, form);
        return "redirect:/admin/users";
    }

    // DELETE
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        users.delete(id);
        return "redirect:/admin/users";
    }
}
