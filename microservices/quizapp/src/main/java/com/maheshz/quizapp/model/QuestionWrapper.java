package com.maheshz.quizapp.model;

import lombok.Data;

/**
 * A Data Transfer Object (DTO) used to send question details to the user.
 * * Purpose: This "wraps" the Question entity but excludes sensitive data
 * like the 'rightAnswer' and 'difficultyLevel'. This ensures that a
 * user cannot see the correct answer by inspecting the API response.
 * * @Data: Lombok annotation to generate getters, setters, and other utility methods.
 */
@Data
public class QuestionWrapper {

    private Integer id;
    private String questionTitle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;

    /**
     * Parameterized constructor to manually map data from the Question Entity
     * to this Wrapper object.
     * * @param id Unique identifier of the question
     * @param questionTitle The actual question text
     * @param option1 First choice
     * @param option2 Second choice
     * @param option3 Third choice
     * @param option4 Fourth choice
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