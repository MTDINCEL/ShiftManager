package com.fabrika.shiftmanager.service;

import com.fabrika.shiftmanager.dto.LoginRequestDTO;
import com.fabrika.shiftmanager.dto.RegisterRequestDTO;
import com.fabrika.shiftmanager.entity.Admin;
import com.fabrika.shiftmanager.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID; // YENİ EKLENDİ: Rastgele şifre (token) üretmek için

@Service
public class AuthService {

    private final AdminRepository adminRepository;

    public AuthService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    // 1. KURAL: Sisteme yeni bir Admin kaydet
    public String registerAdmin(RegisterRequestDTO request) {
        Optional<Admin> existingAdmin = adminRepository.findByUsername(request.getUsername());
        if (existingAdmin.isPresent()) {
            return "Hata: Bu kullanıcı adı zaten kullanılıyor!";
        }

        Admin newAdmin = new Admin();
        newAdmin.setUsername(request.getUsername());
        newAdmin.setPassword(request.getPassword()); // Şimdilik şifreyi düz kaydediyoruz

        adminRepository.save(newAdmin);
        return "Başarılı: Yeni yönetici kaydı oluşturuldu!";
    }

    // 2. KURAL: Giriş yapmaya çalışan kişinin bilgilerini doğrula ve TOKEN ver
    public String login(LoginRequestDTO request) {
        Optional<Admin> admin = adminRepository.findByUsername(request.getUsername());

        // Kullanıcı veritabanında var mı veya şifre hatalı mı?
        if (admin.isEmpty() || !admin.get().getPassword().equals(request.getPassword())) {
            return "Hata: Kullanıcı adı veya şifre yanlış!";
        }

        // YENİ EKLENDİ: Şifre doğruysa ona rastgele ve benzersiz bir anahtar (Token) veriyoruz
        String generatedToken = UUID.randomUUID().toString();

        // Bu anahtarı adminin veritabanındaki satırına kaydediyoruz
        admin.get().setToken(generatedToken);
        adminRepository.save(admin.get());

        // Anahtarı kullanıcıya dönüyoruz
        return "Başarılı: Sisteme giriş yapıldı. Token: " + generatedToken;
    }

    // YENİ EKLENDİ: Kapıdaki bekçi. Gelen token bizim veritabanında var mı?
    public boolean isTokenValid(String token) {
        return adminRepository.findByToken(token).isPresent();
    }
}
