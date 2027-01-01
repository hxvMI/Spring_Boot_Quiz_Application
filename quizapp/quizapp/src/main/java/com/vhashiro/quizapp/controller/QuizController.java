package com.vhashiro.quizapp.controller;

import com.vhashiro.quizapp.entity.QuestionWrapper;
import com.vhashiro.quizapp.entity.UserResponse;
import com.vhashiro.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Exposes quiz creation, retrieval, and submission endpoints. */
@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    /** Creates a quiz from randomly selected questions in the requested category. */
    @PostMapping("create")
    public ResponseEntity<String> startCreateQuiz(@RequestParam String questionCategory,
                                          @RequestParam int numQuestions,
                                          @RequestParam String title) {

        return quizService.createQuiz(questionCategory, numQuestions, title);
    }

    /** Returns quiz questions without exposing their correct answers. */
    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> startGetQuiz(@PathVariable Integer id) {

        return quizService.getQuiz(id);
    }

    /** Submits selected options for scoring. */
    @PostMapping("submit/{id}")
    public ResponseEntity<String> submitQuiz(@PathVariable Integer id,
                                             @RequestBody List<UserResponse> responseList) {

        return quizService.calcResult(id, responseList);
    }
}
