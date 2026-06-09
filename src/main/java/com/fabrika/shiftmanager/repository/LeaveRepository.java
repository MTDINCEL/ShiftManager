package com.fabrika.shiftmanager.repository;

import com.fabrika.shiftmanager.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveRepository extends JpaRepository<Leave, Long> {
}


/*   */
