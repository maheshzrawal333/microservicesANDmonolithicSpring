package com.maheshz.quizapp.service;

import com.maheshz.quizapp.dao.QuestionDao;
import com.maheshz.quizapp.dao.QuizDao;
import com.maheshz.quizapp.model.Question;
import com.maheshz.quizapp.model.QuestionWrapper;
import com.maheshz.quizapp.model.Quiz;
import com.maheshz.quizapp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class responsible for the Core Quiz logic.
 * This class handles the mapping between Quizzes and Questions,
 * data transformation for the UI, and results calculation.
 */
@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuestionDao questionDao;

    /**
     * Logic to create a new Quiz instance.
     * 1. Fetches random questions from the DAO based on category and count.
     * 2. Maps these questions to a new Quiz entity.
     * 3. Saves the Quiz record (and the Join Table mapping) to the database.
     */
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        // Call the custom Native Query from QuestionDao to get random questions
        List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);

        // Persist the quiz object to the 'quiz' and 'quiz_questions' tables
        quizDao.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    /**
     * Logic to convert database 'Question' entities into 'QuestionWrapper' DTOs.
     * * Why? To ensure the correct answers are never sent to the client's browser.
     * * @param id The ID of the quiz to be fetched.
     * @return A list of questions safe for the user to view.
     */
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        // Optional handles the case where the Quiz ID might not exist
        Optional<Quiz> quiz = quizDao.findById(id);

        // Fetch the original questions attached to this quiz
        List<Question> questionsFromDB = quiz.get().getQuestions();
        List<QuestionWrapper> questionForUser = new ArrayList<>();

        // Transform each Question (Entity) into a QuestionWrapper (DTO)
        for (Question q : questionsFromDB) {
            QuestionWrapper qw = new QuestionWrapper(
                    q.getId(),
                    q.getQuestionTitle(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4()
            );
            questionForUser.add(qw);
        }
        return new ResponseEntity<>(questionForUser, HttpStatus.OK);
    }

    /**
     * Logic to calculate the user's score upon submission.
     * Compares the user's selected response against the database's 'rightAnswer'.
     * * @param id The ID of the quiz being submitted.
     * @param responses List of user answers (Response DTOs).
     * @return The total count of correct answers.
     */
    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        // Fetch the quiz from DB to get the correct answers
        Quiz quiz = quizDao.findById(id).get();
        List<Question> questions = quiz.getQuestions();

        int right = 0;
        int i = 0;

        // Iterate through user responses and compare with actual question data
        for(Response response : responses){
            // Logic: Does the string in Response match the string in the Question Entity?
            if (response.getResponse().equals(questions.get(i).getRightAnswer())) {
                right++;
            }
            i++;
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}