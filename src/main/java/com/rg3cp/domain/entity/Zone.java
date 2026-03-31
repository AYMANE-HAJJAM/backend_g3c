package com.rg3cp.domain.entity;

import com.rg3cp.domain.enums.HeritageSensitivity;
import com.rg3cp.domain.enums.ZoneType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "zones")
public class Zone extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_zone_id")
    private Zone parentZone;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private ZoneType type;

    private HeritageSensitivity heritageSensitivity;
}

