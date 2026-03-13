package com.exam.repository;

import com.exam.model.Exam;
import com.exam.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Long> {
    List<Exam> findByStartTimeAfterOrderByStartTimeAsc(LocalDateTime now);
    List<Exam> findByCreatedByOrderByStartTimeDesc(User user);
}
