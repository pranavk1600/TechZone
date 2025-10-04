package com.example.techzone.AdminDataLoader;

import com.example.techzone.model.Admin;
import com.example.techzone.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

@Component
public class AdminDataLoader implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminDataLoader(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (adminRepository.findByEmail("kondhalkarp1600@gmail.com").isEmpty()) {
            Admin admin = new Admin();
            admin.setEmail("kondhalkarp1600@gmail.com");
            admin.setPassword(passwordEncoder.encode("Pranav@123"));
            adminRepository.save(admin);
            System.out.println("Default admin user created.");
        }
    }
}
