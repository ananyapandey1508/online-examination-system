package com.exam.controller;

import com.exam.dto.CreateExamRequest;
import com.exam.dto.ExamSubmissionRequest;
import com.exam.model.Exam;
import com.exam.model.ExamAttempt;
import com.exam.service.ExamService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/exams")
public class ExamController {

    private final ExamService examService;
    private final ObjectMapper objectMapper;

    public ExamController(ExamService examService, ObjectMapper objectMapper) {
        this.examService = examService;
        this.objectMapper = objectMapper;
    }

    @GetMapping("/student/dashboard")
    public Map<String, Object> getStudentDashboard(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            throw new RuntimeException("User not logged in");
        }
        return examService.getStudentDashboard(userId);
    }

    @GetMapping("/examiner/dashboard")
    public Map<String, Object> getExaminerDashboard(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            throw new RuntimeException("User not logged in");
        }
        return examService.getExaminerDashboard(userId);
    }

    @PostMapping("/create")
    public Exam createExam(@RequestBody CreateExamRequest request, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            throw new RuntimeException("User not logged in");
        }
        return examService.createExam(userId, request);
    }

    @GetMapping("/{examId}")
    public Map<String, Object> getExamById(@PathVariable Long examId) {
        return examService.getExamDetails(examId);
    }

    @PostMapping("/{examId}/submit")
    public ExamAttempt submitExam(@PathVariable Long examId,
                                  @RequestParam("answers") String answersJson,
                                  @RequestParam(value = "answerSheet", required = false) MultipartFile answerSheet,
                                  HttpSession session) throws IOException {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            throw new RuntimeException("User not logged in");
        }

        ExamSubmissionRequest request = objectMapper.readValue(answersJson, ExamSubmissionRequest.class);
        return examService.submitExam(userId, examId, request, answerSheet);
    }
}
