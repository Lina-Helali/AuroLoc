package com.example.projetSI.projetSI.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.Objects;

/**
 * Transforme les erreurs de validation metier (IllegalArgumentException)
 * en reponse HTTP 400 au lieu d'une erreur 500.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        String message = Objects.toString(ex.getMessage(), "Requête invalide");
        return ResponseEntity.badRequest().body(Map.of("message", message));
    }
}
