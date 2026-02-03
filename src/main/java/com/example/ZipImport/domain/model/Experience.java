package com.example.ZipImport.domain.model;

import com.example.ZipImport.domain.valueobject.Period;

public class Experience {

    private final String company;
    private final String role;
    private final String description;
    private final Period period;

    public Experience(String company, String role, String description, Period period) {
        if (company == null || company.isBlank()) {
            throw new IllegalArgumentException("Company is required");
        }
        this.company = company;
        this.role = role;
        this.description = description;
        this.period = period;
    }

    public String getCompany() { return company; }
    public String getRole() { return role; }
    public String getDescription() { return description; }
    public Period getPeriod() { return period; }
}