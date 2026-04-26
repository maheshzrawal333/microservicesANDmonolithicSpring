package com.maheshz.question_service.model;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) used for secure data transmission.
 * * * Purpose in Microservices:
 * This class is a "filtered" version of the Question entity. It is used to
 * send question details to the Quiz-Service or Frontend WITHOUT revealing
 * sensitive information like the 'rightAnswer' or 'difficultyLevel'.
 * * * @Data: Lombok annotation to generate getters, setters, toString, and equals methods.
 * @NoArgsConstructor: Generates a default constructor (required by many JSON parsers like Jackson).
 */
@Data
@NoArgsConstructor
public class QuestionWrapper {

    private Integer id;
    private String questionTitle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;

    /**
     * Manual Constructor for creating a wrapper from a Question entity.
     * * @param id The unique ID of the question
     * @param questionTitle The question text
     * @param option1 First multiple choice option
     * @param option2 Second multiple choice option
     * @param option3 Third multiple choice option
     * @param option4 Fourth multiple choice option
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