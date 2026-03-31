package com.rg3cp.repository;

import com.rg3cp.domain.entity.Observation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ObservationRepository extends JpaRepository<Observation, UUID> {

    List<Observation> findByProjectId(UUID projectId);

    List<Observation> findByZoneId(UUID zoneId);
}

