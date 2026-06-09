package com.fabrika.shiftmanager.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class LeaveRequestDTO {
    private Long workerId; // İzin hangi işçiye ait?
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
}


/* Bu sınıf ise dışarıdan (örneğin Postman'den)
yeni bir izin talebi gelirken sadece gerekli bilgileri almak için kullanılacak  */