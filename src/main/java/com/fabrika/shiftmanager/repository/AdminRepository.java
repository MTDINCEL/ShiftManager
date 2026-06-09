package com.fabrika.shiftmanager.repository;

import com.fabrika.shiftmanager.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    // Spring Boot'un gücü: Sadece bu ismi yazarak "Kullanıcı adına göre Admin bul" diyoruz.
    Optional<Admin> findByUsername(String username);

    // YENİ EKLENDİ: Sisteme gelen jetonun bizim veritabanımızda olup olmadığını bulacak
    Optional<Admin> findByToken(String token);
}