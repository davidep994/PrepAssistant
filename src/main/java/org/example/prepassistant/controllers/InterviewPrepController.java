package org.example.prepassistant.controllers;

import jakarta.validation.Valid;
import org.example.prepassistant.dtos.JobPostRequestDTO;
import org.example.prepassistant.entities.JobPosting;
import org.example.prepassistant.services.InterviewPrepService;
import org.example.prepassistant.dtos.GeneratedQuestionsDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prep")
public class InterviewPrepController {

    private final InterviewPrepService prepService;

    // Spring automatically injects our service here
    public InterviewPrepController(InterviewPrepService prepService) {
        this.prepService = prepService;
    }

    // 1. A simple health check endpoint
    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("The AI Prep Assistant is alive and ready!");
    }

    // 2. The main endpoint to generate questions
    @PostMapping("/generate")
    public ResponseEntity<GeneratedQuestionsDTO> generate(@Valid @RequestBody JobPostRequestDTO request) {
        return ResponseEntity.ok(prepService.generateAndSaveQuestions(request.roleTitle(), request.jobDescription()));
    }

    @GetMapping("/all")
    public ResponseEntity<List<JobPosting>> getAll() {
        return ResponseEntity.ok(prepService.getAllStoredPreps());
    }
}
