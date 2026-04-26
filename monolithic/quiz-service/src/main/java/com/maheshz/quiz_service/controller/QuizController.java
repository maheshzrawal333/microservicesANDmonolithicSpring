package com.maheshz.quiz_service.controller;

import com.maheshz.quiz_service.model.QuestionWrapper;
import com.maheshz.quiz_service.model.QuizDto;
import com.maheshz.quiz_service.model.Response;
import com.maheshz.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for the Quiz-Service.
 * This controller serves as the entry point for all quiz-related operations
 * in the microservices ecosystem, including creation, retrieval, and submission.
 */
@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    /**
     * Endpoint to create a new quiz.
     * Unlike the monolith, this uses a QuizDto to wrap multiple parameters
     * into a single Request Body.
     * URL: POST http://localhost:8083/quiz/create
     * @param quizDto Object containing category, number of questions, and title
     * @return Success message with HTTP Status 201 Created
     */
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto){
        return quizService.createQuiz(quizDto.getCategoryName(), quizDto.getNumQuestions(), quizDto.getTitle());
    }

    /**
     * Endpoint to fetch questions for a specific quiz to be displayed to the student.
     * Logic: The Quiz-Service fetches IDs from its own DB, then calls Question-Service
     * to get the actual question details (wrappers).
     * URL: GET http://localhost:8083/quiz/get/{id}
     * @param id The unique ID of the quiz record
     * @return List of QuestionWrappers (Safe data for UI)
     */
    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id){
        return quizService.getQuizQuestions(id);
    }

    /**
     * Endpoint to submit the quiz and calculate the final score.
     * Logic: This service sends the user's responses to the Question-Service
     * via Feign Client to perform the comparison against the 'rightAnswer'.
     * URL: POST http://localhost:8083/quiz/submit/{id}
     * @param id The ID of the quiz being attempted
     * @param responses List of Question IDs and User-selected answers
     * @return Total score (Integer) with HTTP Status 200 OK
     */
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizService.calculateResult(id, responses);
    }
}