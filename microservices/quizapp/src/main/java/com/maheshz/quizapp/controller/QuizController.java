package com.maheshz.quizapp.controller;

import com.maheshz.quizapp.model.QuestionWrapper;
import com.maheshz.quizapp.model.Response;
import com.maheshz.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * The REST Controller for managing Quiz-specific operations.
 * * This controller handles the creation of a quiz, fetching quiz questions for the user,
 * and processing the final submission to calculate scores.
 */
@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    /**
     * Endpoint to create a new quiz by selecting random questions from a category.
     * * URL: POST http://localhost:8081/quiz/create
     * * @RequestParam: Extracts data from the query string (e.g., ?category=Java&numQ=5&title=Quiz1)
     * @param category The subject category for the questions
     * @param numQ Number of questions to include in the quiz
     * @param title The display title for the quiz
     * @return Success message with HTTP Status 201 Created
     */
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title){
        return quizService.createQuiz(category, numQ, title);
    }

    /**
     * Endpoint to fetch the questions of a specific quiz for the student/user.
     * * URL: GET http://localhost:8081/quiz/get/{id}
     * * Note: This returns QuestionWrapper objects (no answers) to prevent cheating.
     * @param id The unique ID of the quiz
     * @return List of QuestionWrappers with HTTP Status 200 OK
     */
    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id){
        return quizService.getQuizQuestions(id);
    }

    /**
     * Endpoint to submit user answers and receive the final score.
     * * URL: POST http://localhost:8081/quiz/submit/{id}
     * * @RequestBody: Accepts a list of Response objects (Question ID + User Answer) as JSON.
     * @param id The unique ID of the quiz being submitted
     * @param responses List of user answers
     * @return Total number of correct answers as an Integer
     */
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizService.calculateResult(id, responses);
    }
}