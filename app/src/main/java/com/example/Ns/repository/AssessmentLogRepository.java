package com.example.Ns.repository;

import com.example.Ns.entity.AssessmentLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssessmentLogRepository extends JpaRepository<AssessmentLog, Long> {
}
