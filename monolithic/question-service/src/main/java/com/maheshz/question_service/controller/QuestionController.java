package com.maheshz.question_service.controller;

import com.maheshz.question_service.model.Question;
import com.maheshz.question_service.model.QuestionWrapper;
import com.maheshz.question_service.model.Response;
import com.maheshz.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for the Question-Service.
 * This controller exposes endpoints for both administrative tasks and
 * inter-service communication with the Quiz-Service.
 */
@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    /**
     * The Environment object is used to access application properties at runtime.
     * In this project, it is used to identify the 'local.server.port' to demonstrate
     * Load Balancing during the B.Tech project presentation.
     */
    @Autowired
    Environment environment;

    /**
     * Fetches all questions.
     * Logs the port number to the console to verify which instance (e.g., 8081 or 8082)
     * handled the request through the Load Balancer.
     * URL: GET http://localhost:PORT/question/allQuestions
     */
    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        // Printing the port to verify Load Balancing logic
        System.out.println("Request received on Port: " + environment.getProperty("local.server.port"));
        return questionService.getAllQuestions();
    }

    /**
     * Returns questions filtered by category.
     * @param category The subject category (e.g., Java)
     */
    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getAllQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionByCategory(category);
    }

    /**
     * Admin endpoint to add a new question to the database.
     * @param question JSON body of the question
     */
    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }

    /**
     * INTERNAL ENDPOINT: Generates a list of random question IDs for a specific category.
     * This is called by the Quiz-Service during quiz creation.
     * URL: GET http://.../question/generate?categoryName=Java&numQuestion=5
     */
    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(
            @RequestParam String categoryName,
            @RequestParam Integer numQuestion){
        return questionService.getQuestionForQuiz(categoryName, numQuestion);
    }

    /**
     * INTERNAL ENDPOINT: Returns a list of QuestionWrappers based on the provided IDs.
     * This is used by the Quiz-Service to display the quiz to the user without showing answers.
     * @param questionId List of IDs stored in the Quiz-Service
     */
    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionId){
        return questionService.getQuestionFromId(questionId);
    }

    /**
     * INTERNAL ENDPOINT: Calculates and returns the score based on user responses.
     * This maintains encapsulation by keeping the 'rightAnswer' logic within the Question-Service.
     * @param responses List of user answers
     */
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        return questionService.getScore(responses);
    }
}