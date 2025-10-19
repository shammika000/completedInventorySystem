package com.InventorySystem.userManagement.config;

import com.InventorySystem.userManagement.entity.User;
import com.InventorySystem.userManagement.entity.UserRole;
import com.InventorySystem.userManagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

//@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        // Create admin if missing
        User admin = repo.findByUsername("admin").orElse(null);
        if (admin == null) {
            admin = new User();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("Admin@123")); // BCrypt
            admin.setEmail("admin@inventory.com");
            admin.setFullName("System Administrator");
            admin.setRole(UserRole.ADMIN);
            admin.setActive(true);
            repo.save(admin);
            System.out.println("Admin created: admin / Admin@123");
        } else {
            // If password is not BCrypt (doesn't start with $2...), fix it
            String stored = admin.getPassword();
            if (stored == null || !stored.startsWith("$2")) {
                admin.setPassword(encoder.encode("Admin@123"));
                repo.save(admin);
                System.out.println("Admin password repaired to BCrypt: admin / Admin@123");
            }
            // Ensure role & active are correct
            if (admin.getRole() == null) {
                admin.setRole(UserRole.ADMIN);
                repo.save(admin);
                System.out.println("Admin role repaired to ADMIN");
            }
            if (!admin.isActive()) {
                admin.setActive(true);
                repo.save(admin);
                System.out.println("Admin reactivated");
            }
        }
    }
}
