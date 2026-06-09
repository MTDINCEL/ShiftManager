package com.fabrika.shiftmanager.controller;

import com.fabrika.shiftmanager.dto.WorkerDTO;
import com.fabrika.shiftmanager.entity.Worker;
import com.fabrika.shiftmanager.service.AuthService;
import com.fabrika.shiftmanager.service.WorkerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workers")
@Tag(name = "2. İşçi Yönetimi (Workers)", description = "Sadece geçerli Token (Anahtar) ile erişilebilen işlemler")
public class WorkerController {

    private final WorkerService workerService;
    private final AuthService authService;

    public WorkerController(WorkerService workerService, AuthService authService) {
        this.workerService = workerService;
        this.authService = authService;
    }

    // İşçi Ekleme
    @PostMapping
    public Worker createWorker(
            @RequestHeader("Auth-Token") String token,
            @RequestBody Worker worker) {

        if (!authService.isTokenValid(token)) {
            throw new RuntimeException("Erişim Reddedildi! Geçersiz veya eksik Token.");
        }

        return workerService.addWorker(worker);
    }

    // İşçileri Listelemek
    @GetMapping
    public List<WorkerDTO> getWorkers(@RequestHeader("Auth-Token") String token) {

        if (!authService.isTokenValid(token)) {
            throw new RuntimeException("Erişim Reddedildi! Geçersiz veya eksik Token.");
        }

        return workerService.getAllWorkers();
    }

    // İşçi Güncelleme (PUT)
    @PutMapping("/{id}")
    public Worker updateWorker(
            @RequestHeader("Auth-Token") String token,
            @PathVariable Long id,
            @RequestBody Worker worker) {

        if (!authService.isTokenValid(token)) {
            throw new RuntimeException("Erişim Reddedildi! Geçersiz veya eksik Token.");
        }

        return workerService.updateWorker(id, worker);
    }

    // İşçi Silme (DELETE)
    @DeleteMapping("/{id}")
    public String deleteWorker(
            @RequestHeader("Auth-Token") String token,
            @PathVariable Long id) {

        if (!authService.isTokenValid(token)) {
            throw new RuntimeException("Erişim Reddedildi! Geçersiz veya eksik Token.");
        }

        workerService.deleteWorker(id);
        return "Başarılı: ID'si " + id + " olan işçi ve ona bağlı tüm izin kayıtları silindi.";
    }
}
