package com.maheshz.quizapp.dao;

import com.maheshz.quizapp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data Access Object (DAO) for the Question entity.
 * * @Repository: Indicates that this interface is a Spring Data repository
 * and provides a mechanism for storage, retrieval, and search behavior.
 * * JpaRepository<Question, Integer>: Extends standard CRUD operations.
 * 'Question' is the entity type, and 'Integer' is the type of the Primary Key.
 */
@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

    /**
     * Derived Query: Spring Data JPA automatically generates the SQL query
     * based on the method name.
     * Logic: SELECT * FROM question WHERE category = :category
     * @param category The category to filter by
     * @return A list of questions belonging to that category
     */
    List<Question> findByCategory(String category);

    /**
     * Native Query: Used when complex SQL logic is required that isn't
     * easily expressed via method names.
     * * Logic:
     * 1. Filters by category.
     * 2. Uses PostgreSQL's 'RANDOM()' to shuffle the results.
     * 3. Uses 'LIMIT' to fetch only the requested number of questions.
     * * @param category The subject category (e.g., Java)
     * @param numQ Total number of questions to fetch for the quiz
     * @return A list of random questions for quiz generation
     */
    @Query(value = "SELECT * FROM question q Where q.category=:category ORDER BY RANDOM() LIMIT :numQ", nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, int numQ);
}