package com.carrental.system;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AdminInitializer implements CommandLineRunner {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username}")
    private String adminUsername;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Override
    public void run(String... args){

        // 1. Does a user with this name already exist?
        if (appUserRepository.findByUsername(adminUsername).isPresent()) {
            log.info("Admin already exists, skipped: {}", adminUsername);
            return;   // if it exists, do nothing and leave the method
        }

        // 2. If the user does not exist, create and fill a new user
        AppUser admin = new AppUser();
        admin.setUsername(adminUsername);
        admin.setPassword(passwordEncoder.encode(adminPassword));   // not direct password, a BCrypt hash
        admin.setRole(Role.ADMIN);

        // 3. Save to database
        appUserRepository.save(admin);
        log.info("Admin created: {}", adminUsername);

    }

}
