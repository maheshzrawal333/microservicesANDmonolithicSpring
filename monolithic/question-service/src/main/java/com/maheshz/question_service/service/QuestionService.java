package com.maheshz.question_service.service;

import com.maheshz.question_service.dao.QuestionDao;
import com.maheshz.question_service.model.Question;
import com.maheshz.question_service.model.QuestionWrapper;
import com.maheshz.question_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * The core Service class for the Question-Service.
 * In a microservices ecosystem, this service is the "Source of Truth" for all question data.
 * It provides endpoints for both standard CRUD and specialized quiz-logic requests.
 */
@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    /**
     * Fetches all questions from the database.
     * Includes exception handling to prevent total service failure during DB downtime.
     */
    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Filters questions based on category.
     * @param category the subject name (e.g., Java, Python)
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
     * Adds a new question to the system.
     * @param question the full entity to be saved
     */
    public ResponseEntity<String> addQuestion(Question question) {
        questionDao.save(question);
        return new ResponseEntity<>("Question added successfully", HttpStatus.CREATED);
    }

    /**
     * CORE MICROSERVICE LOGIC: Generates a list of random question IDs for a quiz.
     * * Why IDs? In microservices, the Quiz-Service only stores IDs to stay lightweight.
     * @param categoryName subject category
     * @param numQuestion number of questions requested
     * @return List of question IDs
     */
    public ResponseEntity<List<Integer>> getQuestionForQuiz(String categoryName, Integer numQuestion) {
        List<Integer> questions = questionDao.findRandomQuestionsByCategory(categoryName, numQuestion);
        return new ResponseEntity<>(questions, HttpStatus.CREATED);
    }

    /**
     * CORE MICROSERVICE LOGIC: Converts a list of IDs into a list of safe wrappers (DTOs).
     * * This is called by the Quiz-Service when it needs to display a quiz to a user.
     * @param questionIds the IDs stored in the Quiz-Service
     * @return List of QuestionWrappers (Safe data without answers)
     */
    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> questionIds) {
        List<QuestionWrapper> wrappers = new ArrayList<>();
        List<Question> questions = new ArrayList<>();

        // Fetch full entities from the database based on provided IDs
        for (Integer id : questionIds) {
            questions.add(questionDao.findById(id).get());
        }

        // Transform entities into safe wrappers (Data Hiding/Encapsulation)
        for (Question question : questions) {
            QuestionWrapper wrapper = new QuestionWrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestionTitle(question.getQuestionTitle());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption3(question.getOption3());
            wrapper.setOption4(question.getOption4());
            wrappers.add(wrapper);
        }

        return new ResponseEntity<>(wrappers, HttpStatus.OK);
    }

    /**
     * CORE MICROSERVICE LOGIC: Validates user answers and returns the final score.
     * * This ensures that the Quiz-Service never has to see the "Right Answers".
     * @param responses list of Response objects (QuestionID + UserAnswer)
     * @return Total count of correct answers
     */
    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int right = 0;
        for (Response response : responses) {
            // Internal database check against the 'rightAnswer' field
            Question question = questionDao.findById(response.getId()).get();
            if (response.getResponse().equals(question.getRightAnswer()))
                right++;
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}