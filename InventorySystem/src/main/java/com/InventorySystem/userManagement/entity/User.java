package com.InventorySystem.userManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity @Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min=3, max=50)
    @Column(unique = true, nullable = false)
    private String username;

    // BCrypt hash will be stored here
    @NotBlank
    private String password;

    @NotBlank @Email
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    private boolean active = true;

    // getters/setters
    public Long getId(){ return id; } public void setId(Long id){ this.id = id; }
    public String getUsername(){ return username; } public void setUsername(String username){ this.username = username; }
    public String getPassword(){ return password; } public void setPassword(String password){ this.password = password; }
    public String getEmail(){ return email; } public void setEmail(String email){ this.email = email; }
    public String getFullName(){ return fullName; } public void setFullName(String fullName){ this.fullName = fullName; }
    public UserRole getRole(){ return role; } public void setRole(UserRole role){ this.role = role; }
    public boolean isActive(){ return active; } public void setActive(boolean active){ this.active = active; }
}
