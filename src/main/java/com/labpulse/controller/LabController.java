package com.labpulse.controller;

import java.io.IOException;
import java.io.InputStream;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.labpulse.model.LabReportResponse;
import com.labpulse.service.MedicalAnalyzer;
import com.labpulse.service.MedicalBenchmarksService;

import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;

@RestController
@RequestMapping("/api")
public class LabController {

    private static final Logger logger = LoggerFactory.getLogger(LabController.class);

    @Value("${langchain4j.google-ai.gemini.api-key}")
    private String apiKey;

    @Value("${langchain4j.google-ai.gemini.model-name}")
    private String modelName;

    @Autowired
    private MedicalBenchmarksService benchmarksService;

    @PostMapping("/analyze/pdf")
    public ResponseEntity<LabReportResponse> analyzeLabReportFromPdf(@RequestParam("file") MultipartFile file) {
        try {
            String extractedText = extractTextFromPDF(file);
            logger.info("Extracted PDF text:\n{}", extractedText);
            
            return analyzeText(extractedText);
        } catch (IOException e) {
            logger.error("Error processing PDF file", e);
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/analyze/text")
    public ResponseEntity<LabReportResponse> analyzeLabReportFromText(@RequestBody String labText) {
        try {
            logger.info("Received text input:\n{}", labText);
            return analyzeText(labText);
        } catch (Exception e) {
            logger.error("Error processing text input", e);
            return ResponseEntity.badRequest().build();
        }
    }

    private ResponseEntity<LabReportResponse> analyzeText(String text) {
        try {
            String medicalBenchmarks = benchmarksService.loadMedicalBenchmarks();
            
            GoogleAiGeminiChatModel model = GoogleAiGeminiChatModel.builder()
                    .apiKey(apiKey)
                    .modelName(modelName)
                    .build();
            
            MedicalAnalyzer analyzer = AiServices.create(MedicalAnalyzer.class, model);
            LabReportResponse response = analyzer.analyzeLabReport(text, medicalBenchmarks);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error analyzing text", e);
            return ResponseEntity.badRequest().build();
        }
    }

    private String extractTextFromPDF(MultipartFile file) throws IOException {
        try (InputStream inputStream = file.getInputStream()) {
            byte[] bytes = inputStream.readAllBytes();
            PDDocument document = Loader.loadPDF(bytes);
            
            PDFTextStripper textStripper = new PDFTextStripper();
            textStripper.setSortByPosition(true);
            return textStripper.getText(document);
        }
    }
}
