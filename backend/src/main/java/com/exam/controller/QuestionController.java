package com.exam.controller;

import com.exam.model.Question;
import com.exam.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/exam/{examId}")
    public Question addQuestion(@PathVariable Long examId, @RequestBody Question question) {
        return questionService.addQuestion(examId, question);
    }

    @GetMapping("/exam/{examId}")
    public List<Question> getQuestionsByExamId(@PathVariable Long examId) {
        return questionService.getQuestionsByExamId(examId);
    }

    @GetMapping("/{questionId}")
    public Question getQuestionById(@PathVariable Long questionId) {
        return questionService.getQuestionById(questionId);
    }

    @PutMapping("/{questionId}")
    public Question updateQuestion(@PathVariable Long questionId, @RequestBody Question question) {
        return questionService.updateQuestion(questionId, question);
    }

    @DeleteMapping("/{questionId}")
    public String deleteQuestion(@PathVariable Long questionId) {
        questionService.deleteQuestion(questionId);
        return "Question deleted successfully";
    }
}
