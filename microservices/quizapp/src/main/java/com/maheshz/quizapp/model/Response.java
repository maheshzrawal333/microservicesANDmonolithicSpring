package com.maheshz.quizapp.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;

/**
 * A simple POJO (Plain Old Java Object) used to capture user submissions.
 * * Purpose: This class acts as a data container when a user submits their
 * answers for a quiz. It maps the Question ID to the user's selected option.
 * * @Data: Lombok annotation that generates Getters, Setters, toString,
 * equals, and hashCode methods.
 * @RequiredArgsConstructor: Generates a constructor for all final fields
 * and fields with @NonNull (not strictly required here but good practice).
 */
@Data
@RequiredArgsConstructor
public class Response {

    // The unique identifier of the question being answered
    private Integer id;

    // The actual answer string selected by the user (e.g., "Paris", "Java", etc.)
    private String response;
}