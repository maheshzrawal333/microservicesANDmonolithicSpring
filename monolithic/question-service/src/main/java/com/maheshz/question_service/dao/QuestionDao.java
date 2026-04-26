package com.maheshz.question_service.dao;

import com.maheshz.question_service.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data Access Object (DAO) for the Question-Service.
 * * * @Repository: Stereotype annotation that marks this interface as a
 * Spring-managed bean responsible for database operations.
 * * JpaRepository<Question, Integer>: Extends the Spring Data JPA repository
 * to gain built-in CRUD (Create, Read, Update, Delete) methods for the 'Question'
 * entity with an 'Integer' Primary Key.
 */
@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

    /**
     * Derived Query Method: Spring Data JPA generates the SQL automatically.
     * Logic: Returns all questions that match a specific category string.
     * @param category The subject (e.g., "Java", "Python")
     * @return List of full Question entities
     */
    List<Question> findByCategory(String category);

    /**
     * Native PostgreSQL Query: Fetches only the IDs of random questions.
     * * * Why return only IDs?
     * In Microservices, the Quiz-Service doesn't store Question objects. It only
     * stores a list of IDs. This keeps the data transfer lightweight.
     * * * Logic:
     * 1. Filters by 'category'.
     * 2. Shuffles the result using PostgreSQL's 'RANDOM()' function.
     * 3. Limits the result set to the requested number of questions.
     * * @param category The subject category
     * @param numQ Number of questions requested
     * @return A list of Integers representing Question IDs
     */
    @Query(value = "SELECT q.id FROM question q Where q.category=:category ORDER BY RANDOM() LIMIT :numQ", nativeQuery = true)
    List<Integer> findRandomQuestionsByCategory(String category, int numQ);
}