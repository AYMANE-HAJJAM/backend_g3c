package com.rg3cp.repository;

import com.rg3cp.domain.entity.Intervention;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InterventionRepository extends JpaRepository<Intervention, UUID> {

    List<Intervention> findByProjectId(UUID projectId);

    List<Intervention> findByZoneId(UUID zoneId);

    List<Intervention> findByDecisionId(UUID decisionId);
}

