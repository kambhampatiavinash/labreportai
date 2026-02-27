package com.labpulse.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Service
public class MedicalBenchmarksService {

    public String loadMedicalBenchmarks() {
        try (InputStream inputStream = getClass().getResourceAsStream("/medical_benchmarks.txt")) {
            if (inputStream == null) {
                throw new RuntimeException("Medical benchmarks file not found");
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load medical benchmarks", e);
        }
    }
}
