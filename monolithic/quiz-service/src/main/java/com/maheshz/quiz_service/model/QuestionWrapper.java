package com.maheshz.quiz_service.model;

import lombok.Data;

/**
 * Data Transfer Object (DTO) for displaying questions to the user.
 * * * Microservices Role:
 * This class is used by the Quiz-Service to receive question data from the
 * Question-Service via Feign Client. It contains only the fields necessary
 * for a student to attempt the quiz, intentionally excluding the 'rightAnswer'.
 * * * @Data: Lombok annotation that generates getters, setters, toString,
 * equals, and hashCode methods at compile time.
 */
@Data
public class QuestionWrapper {

    // Unique identifier of the question (sourced from Question-Service)
    private Integer id;

    // The text of the quiz question
    private String questionTitle;

    // Multiple choice options
    private String option1;
    private String option2;
    private String option3;
    private String option4;

    /**
     * Parameterized constructor used to initialize the wrapper object.
     * * @param id The question's unique database ID
     * @param questionTitle The actual question string
     * @param option1 First option
     * @param option2 Second option
     * @param option3 Third option
     * @param option4 Fourth option
     */
    public QuestionWrapper(Integer id, String questionTitle, String option1, String option2, String option3, String option4) {
        this.id = id;
        this.questionTitle = questionTitle;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
    }
}