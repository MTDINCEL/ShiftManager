package com.fabrika.shiftmanager.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "workers")
@Data
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String department;
    private String shiftType; // SABAH, AKSAM, GECE
    private boolean active = true; // İşçi fabrikada aktif çalışıyor mu?

    // Bir işçinin birden fazla izin kaydı olabilir.
    @OneToMany(mappedBy = "worker", cascade = CascadeType.ALL)
    private List<Leave> leaves;
}

/*   */