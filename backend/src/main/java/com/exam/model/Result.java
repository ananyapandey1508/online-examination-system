package com.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Exam exam;

    @ManyToOne
    private User student;

    private Integer score;
    private Integer totalMarks;
    private LocalDateTime publishedAt;

    public Result() {
    }

    public Long getId() {
        return id;
    }

    public Exam getExam() {
        return exam;
    }

    public User getStudent() {
        return student;
    }

    public Integer getScore() {
        return score;
    }

    public Integer getTotalMarks() {
        return totalMarks;
    }

    public LocalDateTime getPublishedAt() {
        return publishedAt;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }

    public void setStudent(User student) {
        this.student = student;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public void setTotalMarks(Integer totalMarks) {
        this.totalMarks = totalMarks;
    }

    public void setPublishedAt(LocalDateTime publishedAt) {
        this.publishedAt = publishedAt;
    }
}
