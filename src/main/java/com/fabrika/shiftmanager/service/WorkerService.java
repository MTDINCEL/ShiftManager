package com.fabrika.shiftmanager.service;

import com.fabrika.shiftmanager.dto.WorkerDTO;
import com.fabrika.shiftmanager.entity.Worker;
import com.fabrika.shiftmanager.repository.WorkerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkerService {

    private final WorkerRepository workerRepository;

    public WorkerService(WorkerRepository workerRepository) {
        this.workerRepository = workerRepository;
    }

    // 1. KURAL: Yeni bir işçiyi veritabanına kaydet
    public Worker addWorker(Worker worker) {
        return workerRepository.save(worker);
    }

    // 2. KURAL: Veritabanındaki işçileri al, güvenlik için DTO'ya çevir ve listele
    public List<WorkerDTO> getAllWorkers() {
        List<Worker> workers = workerRepository.findAll();

        return workers.stream().map(worker -> {
            WorkerDTO dto = new WorkerDTO();
            dto.setId(worker.getId());
            dto.setFullName(worker.getFirstName() + " " + worker.getLastName());
            dto.setDepartment(worker.getDepartment());
            dto.setShiftType(worker.getShiftType());
            dto.setActive(worker.isActive());
            return dto;
        }).collect(Collectors.toList());
    }

    // 3. KURAL: İşçi Bilgilerini Güncelleme (Cascade/Null Hatalarından Arındırılmış Güvenli Versiyon)
    public Worker updateWorker(Long id, Worker updatedWorker) {
        // 1. Adım: Veritabanındaki mevcut işçiyi ve ona bağlı izinleri (leaves) getiriyoruz
        Worker existingWorker = workerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hata: Güncellenmek istenen işçi bulunamadı! ID: " + id));

        // 2. Adım: Sadece değişmesi gereken ana bilgileri güncelliyoruz
        existingWorker.setFirstName(updatedWorker.getFirstName());
        existingWorker.setLastName(updatedWorker.getLastName());
        existingWorker.setDepartment(updatedWorker.getDepartment());
        existingWorker.setShiftType(updatedWorker.getShiftType());
        existingWorker.setActive(updatedWorker.isActive());

        // 3. Adım: Eğer gelen istekte leaves null ise, veritabanındaki eski izin listesini koruyoruz.
        // Böylece Hibernate ilişkileri koparmaya çalışıp 500 hatası vermez.
        if (updatedWorker.getLeaves() != null) {
            existingWorker.setLeaves(updatedWorker.getLeaves());
        }

        // 4. Adım: Güvenli nesneyi kaydediyoruz
        return workerRepository.save(existingWorker);
    }

    // 4. KURAL: İşçi Silme
    public void deleteWorker(Long id) {
        Worker existingWorker = workerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hata: Silinmek istenen işçi bulunamadı! ID: " + id));

        workerRepository.delete(existingWorker);
    }
}


/*   */
