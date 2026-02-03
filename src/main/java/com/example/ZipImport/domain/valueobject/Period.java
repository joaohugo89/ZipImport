package com.example.ZipImport.domain.valueobject;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Period {

    @Column(name = "start_date")
    private String start;

    @Column(name = "end_date")
    private String end;

    protected Period() {
        // JPA only
    }

    public Period(String start, String end) {
        if (start == null || start.isBlank()) {
            throw new IllegalArgumentException("Start date is required");
        }
        this.start = start;
        this.end = end;
    }

    public boolean isOpen() {
        return end == null || end.isBlank();
    }

    public String getStart() { return start; }
    public String getEnd() { return end; }
}