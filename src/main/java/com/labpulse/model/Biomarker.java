package com.labpulse.model;

public record Biomarker(
    String name,
    String value,
    String unit,
    String flag,
    String insight
) {
    public Biomarker {
        // Validation can be added here if needed
    }
}
