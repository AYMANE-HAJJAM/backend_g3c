package com.rg3cp.repository;

import com.rg3cp.domain.entity.Media;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MediaRepository extends JpaRepository<Media, UUID> {

    List<Media> findByProjectId(UUID projectId);

    List<Media> findByZoneId(UUID zoneId);
}

