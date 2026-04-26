package com.maheshz.quiz_service.feign;

import com.maheshz.quiz_service.model.QuestionWrapper;
import com.maheshz.quiz_service.model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Feign Client Interface for Inter-Service Communication.
 * * @FeignClient("QUESTION-SERVICE"):
 * Tells Spring Cloud to look for a service registered under the name
 * 'QUESTION-SERVICE' in the Eureka Discovery Server.
 * This enables Client-Side Load Balancing (via Spring Cloud LoadBalancer).
 */
@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {

    /**
     * Calls the 'generate' endpoint in Question-Service.
     * Logic: Requests a list of random question IDs based on category and count.
     * Path: GET http://QUESTION-SERVICE/question/generate
     * @param categoryName Filter for question subject
     * @param numQuestion Number of IDs to fetch
     * @return A list of Integers (Question IDs)
     */
    @GetMapping("question/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(
            @RequestParam String categoryName,
            @RequestParam Integer numQuestion);

    /**
     * Calls the 'getQuestions' endpoint in Question-Service.
     * Logic: Sends a list of IDs and receives back full QuestionWrappers (without answers).
     * Path: POST http://QUESTION-SERVICE/question/getQuestions
     * @param questionId List of IDs to be converted into details
     * @return List of QuestionWrappers for UI display
     */
    @PostMapping("question/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(
            @RequestBody List<Integer> questionId);

    /**
     * Calls the 'getScore' endpoint in Question-Service.
     * Logic: Sends user responses for validation and receives the calculated score.
     * Path: POST http://QUESTION-SERVICE/question/getScore
     * @param responses List of User answers (ID + String)
     * @return The final score calculated by the service that holds the 'Right Answers'
     */
    @PostMapping("question/getScore")
    public ResponseEntity<Integer> getScore(
            @RequestBody List<Response> responses);

}