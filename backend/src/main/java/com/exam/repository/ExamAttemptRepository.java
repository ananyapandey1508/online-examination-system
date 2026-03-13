package com.exam.repository;

import com.exam.model.Exam;
import com.exam.model.ExamAttempt;
import com.exam.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExamAttemptRepository extends JpaRepository<ExamAttempt, Long> {
    List<ExamAttempt> findByStudentOrderBySubmittedAtDesc(User student);
    List<ExamAttempt> findByExamAndStudent(Exam exam, User student);
    List<ExamAttempt> findByExamInOrderBySubmittedAtDesc(List<Exam> exams);
    Optional<ExamAttempt> findTopByExamAndStudentOrderBySubmittedAtDesc(Exam exam, User student);
}
