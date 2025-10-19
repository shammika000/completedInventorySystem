package com.InventorySystem.userManagement.service;

import com.InventorySystem.userManagement.entity.User;
import com.InventorySystem.userManagement.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class UserService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public List<User> getAll(){ return repo.findAll(); }

    public User getOrThrow(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Transactional
    public User create(User u){
        u.setPassword(encoder.encode(u.getPassword())); // hash
        return repo.save(u);
    }

    // Public self-registration (role forced to STAFF, unique checks)
    @Transactional
    public User createPublicUser(User u){
        if (repo.existsByUsername(u.getUsername())) throw new IllegalArgumentException("Username already exists");
        if (repo.existsByEmail(u.getEmail())) throw new IllegalArgumentException("Email already exists");
        if (u.getRole() == null) u.setRole(com.InventorySystem.userManagement.entity.UserRole.STAFF);
        u.setActive(true);
        u.setPassword(encoder.encode(u.getPassword()));
        return repo.save(u);
    }

    @Transactional
    public void resetPasswordByEmail(String email, String newPassword){
        User u = repo.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("No user with that email"));
        u.setPassword(encoder.encode(newPassword));
        repo.save(u);
    }

    @Transactional
    public User update(Long id, User form){
        User u = getOrThrow(id);
        u.setEmail(form.getEmail());
        u.setFullName(form.getFullName());
        u.setRole(form.getRole());
        u.setActive(form.isActive());
        if (form.getPassword()!=null && !form.getPassword().isBlank()) {
            u.setPassword(encoder.encode(form.getPassword()));
        }
        return repo.save(u);
    }

    @Transactional
    public void delete(Long id){ repo.deleteById(id); }
}
