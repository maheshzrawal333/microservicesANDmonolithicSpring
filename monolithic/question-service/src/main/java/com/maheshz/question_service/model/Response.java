package com.maheshz.question_service.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;

/**
 * A Data Transfer Object (DTO) used to capture user submissions.
 * * * Role in Microservices:
 * When a student submits a quiz, the Quiz-Service receives a list of these objects.
 * The Quiz-Service then passes this list to the Question-Service (via Feign or RestTemplate)
 * so the Question-Service can compare these answers against the database and calculate the score.
 * * * @Data: Lombok annotation that generates Getters, Setters, toString, equals, and hashCode.
 * @RequiredArgsConstructor: Generates a constructor for all final fields or those marked @NonNull.
 */
@Data
@RequiredArgsConstructor
public class Response {

    // The unique ID of the question being answered
    private Integer id;

    // The answer string selected by the user for the corresponding ID
    private String response;
}