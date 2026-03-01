package org.example.prepassistant;

import org.example.prepassistant.dtos.GeneratedQuestionsDTO;
import org.example.prepassistant.repositories.InterviewQuestionRepository;
import org.example.prepassistant.repositories.JobPostingRepository;
import org.example.prepassistant.services.InterviewPrepService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ai.chat.client.ChatClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) // Tells JUnit to enable Mockito
class InterviewPrepServiceTest {

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private ChatClient chatClient;

    @Mock
    private ChatClient.Builder chatClientBuilder;

    // NECESITAS AMBOS REPOSITORIOS AQUÍ
    @Mock
    private JobPostingRepository jobPostingRepository;

    @Mock
    private InterviewQuestionRepository interviewQuestionRepository;

    private InterviewPrepService interviewPrepService;

    @BeforeEach
    void setUp() {
        // Configuración necesaria para que el constructor no falle
        when(chatClientBuilder.build()).thenReturn(chatClient);

        // CORRECCIÓN: Pasa los tres argumentos en el orden exacto del Service
        interviewPrepService = new InterviewPrepService(
                chatClientBuilder,
                jobPostingRepository,
                interviewQuestionRepository
        );
    }

    @Test
    void generateAndSaveQuestions_ShouldReturnMockedQuestions() {
        // --- ARRANGE ---
        String role = "Junior Java Developer";
        String description = "Must know Spring Boot, PostgreSQL, and basic Docker.";

        // CORRECCIÓN AQUÍ: Usamos setters para evitar errores de constructor
        GeneratedQuestionsDTO mockResponse = new GeneratedQuestionsDTO();
        mockResponse.setQuestions(List.of("What is Dependency Injection?", "How does Docker Compose work?"));

        when(chatClient.prompt()
                .user(anyString())
                .call()
                .entity(GeneratedQuestionsDTO.class))
                .thenReturn(mockResponse);

        // --- ACT ---
        GeneratedQuestionsDTO result = interviewPrepService.generateAndSaveQuestions(role, description);

        // --- ASSERT ---
        assertNotNull(result);
        // Cambia .questions() por .getQuestions() si es una clase normal
        assertEquals(2, result.getQuestions().size());
        assertEquals("What is Dependency Injection?", result.getQuestions().get(0));
    }
}
