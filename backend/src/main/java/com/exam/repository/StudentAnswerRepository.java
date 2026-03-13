package com.exam.repository;

import com.exam.model.ExamAttempt;
import com.exam.model.StudentAnswer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentAnswerRepository extends JpaRepository<StudentAnswer, Long> {
    List<StudentAnswer> findByAttempt(ExamAttempt attempt);
}
