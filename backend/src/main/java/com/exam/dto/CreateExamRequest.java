package com.exam.dto;

import java.util.List;

public class CreateExamRequest {

    private String title;
    private String subject;
    private String startTime;
    private Integer durationMinutes;
    private String instructions;
    private boolean requiresAnswerSheet;
    private List<QuestionInput> questions;

    public CreateExamRequest() {
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public String getStartTime() {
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

    public List<QuestionInput> getQuestions() {
        return questions;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setStartTime(String startTime) {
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

    public void setQuestions(List<QuestionInput> questions) {
        this.questions = questions;
    }

    public static class QuestionInput {
        private String text;
        private String optionA;
        private String optionB;
        private String optionC;
        private String optionD;
        private String correctOption;
        private Integer marks;

        public QuestionInput() {
        }

        public String getText() {
            return text;
        }

        public String getOptionA() {
            return optionA;
        }

        public String getOptionB() {
            return optionB;
        }

        public String getOptionC() {
            return optionC;
        }

        public String getOptionD() {
            return optionD;
        }

        public String getCorrectOption() {
            return correctOption;
        }

        public Integer getMarks() {
            return marks;
        }

        public void setText(String text) {
            this.text = text;
        }

        public void setOptionA(String optionA) {
            this.optionA = optionA;
        }

        public void setOptionB(String optionB) {
            this.optionB = optionB;
        }

        public void setOptionC(String optionC) {
            this.optionC = optionC;
        }

        public void setOptionD(String optionD) {
            this.optionD = optionD;
        }

        public void setCorrectOption(String correctOption) {
            this.correctOption = correctOption;
        }

        public void setMarks(Integer marks) {
            this.marks = marks;
        }
    }
}
