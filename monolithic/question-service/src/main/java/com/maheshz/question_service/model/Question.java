package com.maheshz.question_service.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * The Entity class representing the 'Question' table in the Question-Service database.
 * * In a Microservices architecture, this model is managed exclusively by the
 * Question-Service. Other services (like Quiz-Service) do not have direct access
 * to this table and must interact with this data via REST APIs.
 * * @Data: Lombok annotation that generates Getters, Setters, toString, and
 * required constructors at compile time to reduce boilerplate code.
 * @Entity: Marks this class as a persistent Java object (JPA Entity).
 * @Table: Explicitly maps this entity to the "question" table in PostgreSQL.
 */
@Data
@Entity
@Table(name="question")
public class Question {

    /**
     * The Primary Key for the question.
     * @Id: Marks this field as the unique identifier.
     * @GeneratedValue: Strategy 'IDENTITY' tells PostgreSQL to use its
     * auto-increment (SERIAL) feature to manage IDs.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // The text of the question (e.g., "What is the capital of India?")
    private String questionTitle;

    // Possible answers for the multiple-choice format
    private String option1;
    private String option2;
    private String option3;
    private String option4;

    // The correct answer string (used by this service to calculate scores)
    private String rightAnswer;

    // Metadata used for filtering (e.g., Easy, Medium, Hard)
    private String difficultylevel;

    // The subject category (e.g., Java, Python) used for quiz generation
    private String category;
}