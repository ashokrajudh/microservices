package com.aaslin.question_service.controllers;


import com.aaslin.question_service.models.Question;
import com.aaslin.question_service.models.QuestionWrapper;
import com.aaslin.question_service.models.Response;
import com.aaslin.question_service.services.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }


    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> addQuestion(@PathVariable int id) {
        return questionService.deleteQuestionById(id);
    }


    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuix(
            @RequestParam String category, @RequestParam int numberOfQuestions
    )
    {
        return questionService.getQuestionsForQuiz(category, numberOfQuestions);
    }

    @PostMapping ("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsByIds(
            @RequestBody List<Integer> questionIds
    )
    {
        return questionService.getQuestionsByIds(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses)
    {

        return questionService.getScore(responses);
    }

}
