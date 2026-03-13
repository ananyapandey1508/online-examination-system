package com.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String subject;
    private LocalDateTime startTime;
    private Integer durationMinutes;

    @Column(length = 2000)
    private String instructions;

    private boolean requiresAnswerSheet;

    @ManyToOne
    private User createdBy;

    public Exam() {
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public String getInstructions() {
        return instructions;
    }

    public boolean isRequiresAnswerSheet() {
        return requiresAnswerSheet;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public void setRequiresAnswerSheet(boolean requiresAnswerSheet) {
        this.requiresAnswerSheet = requiresAnswerSheet;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }
}
