package com.rg3cp.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "actors")
public class Actor extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String role;

    private String organization;
}

