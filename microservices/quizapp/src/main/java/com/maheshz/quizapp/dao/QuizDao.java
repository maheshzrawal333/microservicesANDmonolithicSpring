package com.maheshz.quizapp.dao;

import com.maheshz.quizapp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Data Access Object (DAO) for the Quiz entity.
 * * @Repository: Stereotype annotation indicating that this interface
 * manages database exceptions and is a candidate for Spring's dependency injection.
 * * JpaRepository<Quiz, Integer>:
 * - 'Quiz' tells JPA which entity this repository manages.
 * - 'Integer' specifies the type of the Primary Key (@Id) defined in the Quiz model.
 * * Note: By extending JpaRepository, we get full CRUD (Create, Read, Update, Delete)
 * functionality and Pagination support without writing a single line of SQL.
 */
@Repository
public interface QuizDao extends JpaRepository<Quiz, Integer> {
    // Standard CRUD methods like save(), findById(), and delete()
    // are inherited automatically.
}