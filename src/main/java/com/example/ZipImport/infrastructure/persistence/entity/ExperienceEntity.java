package com.example.ZipImport.infrastructure.persistence.entity;

import com.example.ZipImport.domain.valueobject.Period;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "experiences")
@Getter
@NoArgsConstructor
public class ExperienceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String company;
    private String role;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Embedded
    private Period period;

    public ExperienceEntity(
        String company,
        String role,
        String description,
        Period period
    ) {
        this.company = company;
        this.role = role;
        this.description = description;
        this.period = period;
    }
}
