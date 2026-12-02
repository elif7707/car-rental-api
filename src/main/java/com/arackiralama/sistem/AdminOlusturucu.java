package com.arackiralama.sistem;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AdminOlusturucu implements CommandLineRunner {

    private final KullaniciRepository kullaniciRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username}")
    private String adminKullaniciAdi;

    @Value("${app.admin.password}")
    private String adminSifre;

    @Override
    public void run(String... args){

        // 1. Does a user with this name already exist?
        if (kullaniciRepository.findByKullaniciAdi(adminKullaniciAdi).isPresent()) {
            log.info("Admin zaten var, atlandı: {}", adminKullaniciAdi);
            return;   // varsa hiçbir şey yapma, metottan çık
        }

        // 2. If the user does not exist, create and fill a new user
        Kullanici admin = new Kullanici();
        admin.setKullaniciAdi(adminKullaniciAdi);
        admin.setSifre(passwordEncoder.encode(adminSifre));   // not direct password, a BCrypt hash
        admin.setRol("ADMIN");

        // 3. Save to database
        kullaniciRepository.save(admin);
        log.info("Admin oluşturuldu: {}", adminKullaniciAdi);

    }

}
