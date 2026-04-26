package com.maheshz.quizapp.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

/**
 * The Entity class representing a Quiz session.
 * * @Data: Lombok annotation that bundles @Getter, @Setter, @ToString,
 * @EqualsAndHashCode, and @RequiredArgsConstructor.
 * @Entity: Marks this class as a JPA entity to be mapped to the database.
 */
@Data
@Entity
public class Quiz {

    /**
     * Primary Key for the Quiz table.
     * IDENTITY strategy ensures the database (PostgreSQL) handles the
     * auto-increment logic for new quiz entries.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // The name or heading of the quiz (e.g., "Core Java Basics")
    private String title;

    /**
     * Defines a Many-to-Many relationship between Quiz and Question.
     * * Why Many-to-Many?
     * 1. One Quiz can contain many different Questions.
     * 2. One Question can be part of many different Quizzes.
     * * Hibernate will automatically create a "Join Table" (likely named quiz_questions)
     * in PostgreSQL to manage the mapping of quiz_id to question_id.
     */
    @ManyToMany
    private List<Question> questions;
}