package com.fabrika.shiftmanager.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "leaves")
@Data
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate startDate;
    private LocalDate endDate;
    private String reason; // Yıllık İzin, Sağlık Raporu vb.
    private String status; // BEKLEMEDE, ONAYLANDI, REDDEDİLDİ

    // Hangi işçinin izni olduğunu belirtiyoruz.
    @ManyToOne
    @JoinColumn(name = "worker_id")
    private Worker worker;
}


/* Bu sınıf işçilerin izin durumlarını tutacak   */
