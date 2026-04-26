package com.maheshz.quizapp.service;

import com.maheshz.quizapp.dao.QuestionDao;
import com.maheshz.quizapp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for handling Business Logic related to Questions.
 * * @Service: Indicates that this class is a 'Service' bean in the Spring context,
 * housing the logic that bridges the Controller and the DAO layers.
 */
@Service
public class QuestionService {

    // Dependency Injection of the DAO layer to interact with the PostgreSQL database
    @Autowired
    QuestionDao questionDao;

    /**
     * Business logic to fetch all questions.
     * Includes exception handling to ensure the API doesn't crash if the database is down.
     * * @return ResponseEntity containing a list of questions and an HTTP Status code.
     */
    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            // Returns all rows from the 'question' table with 200 OK
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            // Logs the error to the console for the developer
            e.printStackTrace();
        }
        // Returns an empty list with 400 Bad Request if something goes wrong
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Logic to filter questions based on a specific category (e.g., Java, Python).
     * * @param category The name of the subject category
     * @return List of questions matching the category
     */
    public ResponseEntity<List<Question>> getQuestionByCategory(String category) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Logic to save a new question provided by the admin.
     * * @param question The Question object to be saved
     * @return Success message with 201 Created status
     */
    public ResponseEntity<String> addQuestion(Question question) {
        // Saves the entity using Spring Data JPA's save method
        questionDao.save(question);
        return new ResponseEntity<>("Question added successfully", HttpStatus.CREATED);
    }
}