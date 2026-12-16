package com.carrental.system;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest request) {

        // 1. request'teki kullanıcı adı alınmışsa:
        //    throw new ConflictException("Username is already taken");

        // 2. yeni bir AppUser oluştur

        // 3. doldur:
        //    username  → request'ten
        //    password  → request'teki şifre, passwordEncoder.encode(...) ile hashlenmiş
        //    role      → Role.CUSTOMER

        // 4. appUserRepository ile kaydet
    }


}
