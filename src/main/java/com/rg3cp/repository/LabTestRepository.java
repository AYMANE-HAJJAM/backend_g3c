package com.rg3cp.repository;

import com.rg3cp.domain.entity.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LabTestRepository extends JpaRepository<LabTest, UUID> {

    List<LabTest> findByZoneId(UUID zoneId);
}

