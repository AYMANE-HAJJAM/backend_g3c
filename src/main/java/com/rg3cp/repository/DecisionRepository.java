package com.rg3cp.repository;

import com.rg3cp.domain.entity.Decision;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DecisionRepository extends JpaRepository<Decision, UUID> {

    List<Decision> findByProjectId(UUID projectId);

    List<Decision> findByZoneId(UUID zoneId);

    List<Decision> findByObservationId(UUID observationId);
}

