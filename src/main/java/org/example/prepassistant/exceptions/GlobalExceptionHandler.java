package org.example.prepassistant.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Error cuando fallan las validaciones (@NotBlank)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    // 2. Error cuando Ollama no responde o el modelo no existe
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleAiErrors(RuntimeException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        if (ex.getMessage().contains("Ollama")) {
            errorResponse.put("error", "El motor de IA (Ollama) no está disponible. Verifica que esté corriendo.");
        } else {
            errorResponse.put("error", "Ocurrió un error inesperado: " + ex.getMessage());
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleJsonErrors(HttpMessageNotReadableException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "La IA generó una respuesta con formato inválido. Por favor, intenta de nuevo.");
        response.put("detalle", "Error de parseo JSON.");
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(response);
    }
}
