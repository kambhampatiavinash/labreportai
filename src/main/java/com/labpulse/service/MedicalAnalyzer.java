package com.labpulse.service;

import com.labpulse.model.LabReportResponse;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface MedicalAnalyzer {

    @SystemMessage("You are an expert medical lab assistant. Extract biomarkers from lab text and explain them simply for patients. Use medical benchmarks to compare results. Mark values as High/Low if outside reference range. Provide supportive insights. Respond in JSON format matching LabReportResponse schema.")
    @UserMessage("Lab Report: {{labText}}\n\nMedical Context: {{medicalBenchmarks}}")
    LabReportResponse analyzeLabReport(@V("labText") String labText, @V("medicalBenchmarks") String medicalBenchmarks);
}