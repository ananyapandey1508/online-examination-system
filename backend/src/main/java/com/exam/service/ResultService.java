package com.exam.service;

import com.exam.model.Result;
import com.exam.model.User;
import com.exam.repository.ResultRepository;
import com.exam.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    private final ResultRepository resultRepository;
    private final UserRepository userRepository;

    public ResultService(ResultRepository resultRepository, UserRepository userRepository) {
        this.resultRepository = resultRepository;
        this.userRepository = userRepository;
    }

    public List<Result> getStudentResults(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return resultRepository.findByStudentOrderByPublishedAtDesc(student);
    }

    public Result getResultByExamAndStudent(com.exam.model.Exam exam, User student) {
        return resultRepository.findByExamAndStudent(exam, student)
                .orElseThrow(() -> new RuntimeException("Result not found"));
    }
}
