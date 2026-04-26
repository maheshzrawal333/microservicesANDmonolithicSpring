package com.maheshz.quizapp.controller;

import com.maheshz.quizapp.model.Question;
import com.maheshz.quizapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * The REST Controller for managing Questions.
 * * @RestController: Combines @Controller and @ResponseBody. It tells Spring
 * that the return values of methods should be bound to the web response body.
 * @RequestMapping("question"): Defines the base URL path for all endpoints
 * in this controller (e.g., http://localhost:8081/question/...)
 */
@RestController
@RequestMapping("question")
public class QuestionController {

    // Dependency Injection: Injecting the Service layer to handle business logic
    @Autowired
    QuestionService questionService;

    /**
     * Endpoint to fetch every question available in the database.
     * * URL: GET http://localhost:8081/question/allQuestions
     * @return List of all Question objects with HTTP Status 200 OK
     */
    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    /**
     * Endpoint to fetch questions filtered by their category.
     * * URL: GET http://localhost:8081/question/category/{category_name}
     * * @PathVariable: Extracts the value from the URL (e.g., "Java") and
     * passes it to the method parameter.
     * @param category The name of the subject (e.g., Java, Python)
     * @return List of questions for that category
     */
    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getAllQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionByCategory(category);
    }

    /**
     * Endpoint to add a new question to the database.
     * * URL: POST http://localhost:8081/question/add
     * * @RequestBody: Maps the incoming JSON data from the request body
     * directly into a Question object.
     * @param question The JSON representation of a question
     * @return A success message with HTTP Status 201 Created
     */
    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }
}