package com.fabrika.shiftmanager.dto;

import lombok.Data;

@Data
public class WorkerDTO {
    private Long id;
    private String fullName; // İsim ve soyisimi birleştirip tek alanda döneceğiz (Şık bir dokunuş!)
    private String department;
    private String shiftType;
    private boolean active;
}



/*  Bu sınıf, dışarıya işçi bilgilerini dönerken şifre,
 özel id veya gereksiz ilişkileri gizlemek için kullanılır. */