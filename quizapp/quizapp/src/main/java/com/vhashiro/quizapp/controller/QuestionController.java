package com.vhashiro.quizapp.controller;

import com.vhashiro.quizapp.entity.Question;
import com.vhashiro.quizapp.service.QuestionService;
import com.vhashiro.quizapp.service.QuestionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Exposes endpoints for listing, filtering, and adding questions. */
@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    /** Returns all stored questions. */
    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> startGetQuestionsList() {
        return questionService.getQuestionsList();
    }

    /** Returns questions matching the requested category. */
    @GetMapping("category/{categoryName}")
    public ResponseEntity<List<Question>> startGetQuestionsListCategory(@PathVariable String categoryName) {
        return questionService.getQuestionsListCategory(categoryName);
    }

    /** Persists a new question. */
    @PostMapping("add")
    public ResponseEntity<String> startAddQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }
}
