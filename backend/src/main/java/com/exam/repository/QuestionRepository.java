package com.exam.repository;

import com.exam.model.Exam;
import com.exam.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByExamIdOrderByIdAsc(Long examId);
    List<Question> findByExamOrderByIdAsc(Exam exam);
}
