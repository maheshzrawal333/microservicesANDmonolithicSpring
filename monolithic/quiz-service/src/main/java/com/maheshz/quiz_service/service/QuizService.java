package com.maheshz.quiz_service.service;

import com.maheshz.quiz_service.dao.QuizDao;
import com.maheshz.quiz_service.feign.QuizInterface;
import com.maheshz.quiz_service.model.QuestionWrapper;
import com.maheshz.quiz_service.model.Quiz;
import com.maheshz.quiz_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for Quiz management in a Microservices environment.
 * * This service does not handle Question data directly. Instead, it coordinates
 * between the local Quiz database and the remote Question-Service using Feign.
 */
@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    /**
     * Injected Feign Client interface.
     * Spring provides the implementation to handle REST calls to 'QUESTION-SERVICE'.
     */
    @Autowired
    QuizInterface quizInterface;

    /**
     * Logic to create a Quiz.
     * 1. Calls Question-Service to get a list of random question IDs.
     * 2. Saves only the Title and the List of IDs in the local 'quizdb'.
     * * @param category The subject category
     * @param numQ Number of questions requested
     * @param title Quiz name
     * @return Success message
     */
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        // Inter-service call: Get IDs from Question-Service
        List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsIds(questions); // Stores only Integers, not full objects

        // Persist to local quizdb
        quizDao.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    /**
     * Logic to fetch questions for the user.
     * 1. Retrieves the list of IDs from the local database.
     * 2. Calls Question-Service to get the 'QuestionWrapper' details for those specific IDs.
     * * @param id The Quiz ID
     * @return List of QuestionWrappers (Safe for UI)
     */
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        // Fetch quiz metadata from local DB
        Quiz quiz = quizDao.findById(id).get();
        List<Integer> questionsIds = quiz.getQuestionsIds();

        // Inter-service call: Exchange IDs for full Question Details (Wrappers)
        ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionFromId(questionsIds);

        return questions;
    }

    /**
     * Logic to calculate the final result.
     * 1. Receives user responses.
     * 2. Forwards those responses to the Question-Service to be graded.
     * * Why? Because only Question-Service knows the 'Right Answer'.
     * * @param id The Quiz ID
     * @param responses List of User answers
     * @return The final score calculated by Question-Service
     */
    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        // Inter-service call: Delegate scoring logic to the Question-Service
        ResponseEntity<Integer> score = quizInterface.getScore(responses);
        return score;
    }
}