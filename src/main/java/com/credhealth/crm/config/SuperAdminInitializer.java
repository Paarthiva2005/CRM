package com.credhealth.crm.config;

import com.credhealth.crm.entity.User;
import com.credhealth.crm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// Runs once at startup: creates the Super Admin from .env if no account exists yet
@Component
public class SuperAdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String email;
    private final String password;

    public SuperAdminInitializer(UserRepository userRepository,
                                 PasswordEncoder passwordEncoder,
                                 @Value("${app.super-admin.email}") String email,
                                 @Value("${app.super-admin.password}") String password) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.email = email.trim().toLowerCase();
        this.password = password;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        User superAdmin = new User();
        superAdmin.setName("Super Admin");
        superAdmin.setEmail(email);
        superAdmin.setPassword(passwordEncoder.encode(password));
        userRepository.save(superAdmin);

        System.out.println("Super Admin created: " + email);
    }
}
