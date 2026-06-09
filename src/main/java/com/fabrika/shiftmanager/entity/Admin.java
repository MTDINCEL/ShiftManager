package com.fabrika.shiftmanager.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "admins")
@Data
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // Kullanıcı adı benzersiz (unique) olmalı, iki kişi aynı adı alamaz.

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;
    private String role = "ADMIN"; // Şimdilik herkesi Admin yapıyoruz
    private String token; // YENİ EKLENDİ: Güvenlik anahtarını tutacağımız alan
}