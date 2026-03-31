package com.rg3cp.repository;

import com.rg3cp.domain.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DocumentRepository extends JpaRepository<Document, UUID> {

    List<Document> findByProjectId(UUID projectId);

    List<Document> findByZoneId(UUID zoneId);
}

