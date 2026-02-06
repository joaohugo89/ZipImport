package com.example.ZipImport.infrastructure.persistence.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "import_executions")
@Getter
@NoArgsConstructor
public class StatusProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status;

    private int experiencesCount;
    private int certificationsCount;

    private LocalDateTime importedAt;

    public StatusProfileEntity(String status, int experiencesCount, int certificationsCount) {
        this.status = status;
        this.experiencesCount = experiencesCount;
        this.certificationsCount = certificationsCount;
        this.importedAt = LocalDateTime.now();
    }
}