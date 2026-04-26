package com.maheshz.quiz_service.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

/**
 * The Entity class representing a Quiz in the Quiz-Microservice.
 * * * Microservices Design Change:
 * Unlike the Monolith, this service does NOT have access to the 'Question' table.
 * Therefore, it stores only the IDs of the questions. This is known as
 * "Loose Coupling" between microservices.
 * * * @Data: Lombok annotation to generate getters, setters, and other utility methods.
 * @Entity: Marks this class as a persistent object in the 'quizdb' database.
 */
@Data
@Entity
public class Quiz {

    /**
     * Primary Key for the Quiz record in the local 'quizdb'.
     * IDENTITY strategy allows PostgreSQL to handle auto-incrementing the ID.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // The display name of the quiz (e.g., "Spring Boot Advanced Quiz")
    private String title;

    /**
     * @ElementCollection:
     * This annotation is used to store a list of basic types (Integers) in a separate table.
     * * * Why not @ManyToMany?
     * Because the 'Question' class doesn't exist in this microservice's database.
     * Instead of mapping to an object, we map to a list of IDs which we will
     * later send to the Question-Service to fetch the actual question details.
     * * Hibernate will create a join table (e.g., quiz_questions_ids) to store these values.
     */
    @ElementCollection
    private List<Integer> questionsIds;
}