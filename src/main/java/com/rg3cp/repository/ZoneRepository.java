package com.rg3cp.repository;

import com.rg3cp.domain.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ZoneRepository extends JpaRepository<Zone, UUID> {

    List<Zone> findByProjectId(UUID projectId);
}

