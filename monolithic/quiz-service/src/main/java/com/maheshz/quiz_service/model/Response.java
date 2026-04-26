package com.maheshz.quiz_service.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;

/**
 * A Data Transfer Object (DTO) that captures a user's answer for a specific question.
 * * * Microservices Role:
 * 1. The Frontend sends a List of these objects to the Quiz-Service.
 * 2. The Quiz-Service then forwards this List to the Question-Service via Feign Client.
 * 3. The Question-Service performs the actual comparison and returns the final score.
 * * * @Data: Lombok annotation to generate Getters, Setters, and utility methods.
 * @RequiredArgsConstructor: Generates a constructor for all final or @NonNull fields.
 */
@Data
@RequiredArgsConstructor
public class Response {

    // The ID of the question the student is answering
    private Integer id;

    // The answer string selected by the student (e.g., "Option A")
    private String response;
}