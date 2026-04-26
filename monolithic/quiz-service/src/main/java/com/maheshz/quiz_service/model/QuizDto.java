package com.maheshz.quiz_service.model;

import lombok.Data;

/**
 * Data Transfer Object (DTO) for Quiz Creation requests.
 * * * Purpose:
 * This class is used to "package" the incoming request parameters from the user
 * (Admin/Frontend) into a single object. Instead of sending multiple separate
 * @RequestParams, we send this DTO to the service layer.
 * * * @Data: Lombok annotation to generate Getters, Setters, toString,
 * and required constructors automatically.
 */
@Data
public class QuizDto {

    // The subject category for the questions (e.g., "Java", "Spring Boot")
    String categoryName;

    // The total number of questions to be fetched from the Question-Service
    Integer numQuestions;

    // The display name or title of the quiz session
    String title;
}