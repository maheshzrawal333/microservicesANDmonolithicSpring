package com.maheshz.quizapp.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * The Entity class representing a Question in the quiz.
 * * @Data: A Lombok annotation that generates Getters, Setters, toString,
 * equals, and hashCode methods automatically at compile time.
 * @Entity: Specifies that this class is a JPA entity and is mapped to a database table.
 * @Table: Specifies the primary table for the annotated entity (table name: "question").
 */
@Data
@Entity
@Table(name="question")
public class Question {

    /**
     * @Id: Marks this field as the primary key of the entity.
     * @GeneratedValue: Defines the strategy for primary key generation.
     * IDENTITY: Relies on the PostgreSQL serial/auto-increment column.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // The actual text of the quiz question
    private String questionTitle;

    // Choice options for the user
    private String option1;
    private String option2;
    private String option3;
    private String option4;

    // Stores the correct string value (must match one of the options)
    private String rightAnswer;

    // Metadata for filtering: Easy, Medium, or Hard
    private String difficultylevel;

    // Subject category: e.g., Java, Python, SQL
    private String category;
}