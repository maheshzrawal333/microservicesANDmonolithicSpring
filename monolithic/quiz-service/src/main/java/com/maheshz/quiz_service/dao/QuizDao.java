package com.maheshz.quiz_service.dao;

import com.maheshz.quiz_service.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Data Access Object (DAO) for the Quiz-Service.
 * * * @Repository: Stereotype annotation that marks this interface as a
 * Spring-managed Data Access component. It enables automatic exception translation
 * from database-specific errors into Spring's DataAccessException hierarchy.
 * * * JpaRepository<Quiz, Integer>:
 * By extending JpaRepository, we gain access to a full suite of CRUD methods
 * (save, findById, delete, etc.) for the 'Quiz' entity, which uses an
 * 'Integer' as its Primary Key.
 * * * Microservices Role:
 * This repository only interacts with the 'quiz' table in 'quizdb'. It does
 * not know about the 'question' table, as that is managed by the Question-Service.
 */
@Repository
public interface QuizDao extends JpaRepository<Quiz, Integer> {
    // Basic CRUD operations are inherited from JpaRepository.
    // Logic for mapping Question IDs to a Quiz is handled here via JPA.
}