package com.labpulse.model;

import java.util.List;

public record LabReportResponse(
    String summary,
    String status,
    List<Biomarker> biomarkers
) {
    public LabReportResponse {
        // Validation for status
        if (status != null && !status.equals("Normal") && !status.equals("Alert")) {
            throw new IllegalArgumentException("Status must be either 'Normal' or 'Alert'");
        }
    }
}
