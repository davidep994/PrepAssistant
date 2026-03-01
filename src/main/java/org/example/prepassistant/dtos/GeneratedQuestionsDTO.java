package org.example.prepassistant.dtos;

import java.util.List;

public class GeneratedQuestionsDTO {
    private String role;
    private List<String> questions; // El nombre debe coincidir

    // Constructor vacío (obligatorio para que Jackson/Ollama lo llenen)
    public GeneratedQuestionsDTO() {}

    // Getter para role
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // EL MÉTODO QUE TE FALTA O ESTÁ MAL ESCRITO:
    public List<String> getQuestions() {
        return questions;
    }

    public void setQuestions(List<String> questions) {
        this.questions = questions;
    }
}