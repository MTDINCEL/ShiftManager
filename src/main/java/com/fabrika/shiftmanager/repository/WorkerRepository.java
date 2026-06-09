package com.fabrika.shiftmanager.repository;

import com.fabrika.shiftmanager.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkerRepository extends JpaRepository<Worker, Long> {
    // İleride buraya özel veritabanı sorguları da ekleyeceğiz.
}


/*   */