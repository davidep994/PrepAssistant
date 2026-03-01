package org.example.prepassistant.services;

import org.example.prepassistant.dtos.GeneratedQuestionsDTO;
import org.example.prepassistant.entities.InterviewQuestion;
import org.example.prepassistant.entities.JobPosting;
import org.example.prepassistant.repositories.InterviewQuestionRepository;
import org.example.prepassistant.repositories.JobPostingRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class InterviewPrepService {

    private final ChatClient chatClient;
    private final JobPostingRepository jobPostingRepository;
    private final InterviewQuestionRepository interviewQuestionRepository;

    public InterviewPrepService(ChatClient.Builder chatClientBuilder,
                                JobPostingRepository jobPostingRepository,
                                InterviewQuestionRepository interviewQuestionRepository) {
        this.chatClient = chatClientBuilder.build();
        this.jobPostingRepository = jobPostingRepository;
        this.interviewQuestionRepository = interviewQuestionRepository;
    }

    @Transactional
    public GeneratedQuestionsDTO generateAndSaveQuestions(String roleTitle, String jobDescription) {

        // 1. Crear y guardar la vacante (Padre)
        JobPosting jobPosting = new JobPosting();
        jobPosting.setRoleTitle(roleTitle);
        jobPosting.setDescription(jobDescription);
        JobPosting savedPosting = jobPostingRepository.save(jobPosting);

        // 2. Definir el Prompt (limpio para evitar errores de Template)
        String promptText = "Actúa como un reclutador técnico experto. " +
                "Para el puesto de: " + roleTitle + ". " +
                "Basándote en esta descripción: " + jobDescription + ". " +
                "Genera exactamente 5 preguntas técnicas de entrevista. " +
                "Responde estrictamente en formato JSON con los campos 'role' (string) y 'questions' (lista de strings).";

        // 3. Llamada a Ollama y conversión automática a DTO
        GeneratedQuestionsDTO aiResponse = chatClient.prompt()
                .user(promptText)
                .call()
                .entity(GeneratedQuestionsDTO.class);

        // 4. Mapear las preguntas de la IA a Entidades y guardarlas (Hijos)
        if (aiResponse != null && aiResponse.getQuestions() != null) {
            List<InterviewQuestion> questionsToSave = new ArrayList<>();

            for (String questionText : aiResponse.getQuestions()) {
                InterviewQuestion question = new InterviewQuestion();
                question.setQuestionText(questionText);
                question.setJobPosting(savedPosting); // Establece la relación (FK)
                questionsToSave.add(question);
            }

            interviewQuestionRepository.saveAll(questionsToSave);
        }

        return aiResponse;
    }

    public List<JobPosting> getAllStoredPreps() {
        return jobPostingRepository.findAll();
    }
}