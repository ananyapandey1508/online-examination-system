package com.exam.repository;

import com.exam.model.Exam;
import com.exam.model.Result;
import com.exam.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByStudentOrderByPublishedAtDesc(User student);
    List<Result> findByExamInOrderByPublishedAtDesc(List<Exam> exams);
    Optional<Result> findByExamAndStudent(Exam exam, User student);
}
