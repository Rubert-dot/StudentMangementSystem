package com.example.studentmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.studentmanagement.entity.Admission; // Correct-ana package path

@Repository
public interface AdmissionRepository extends JpaRepository<Admission, Long> {
    
    List<Admission> findByStatus(String status);
    
    
    List<Admission> findAllByOrderByEntranceScoreDesc();
}