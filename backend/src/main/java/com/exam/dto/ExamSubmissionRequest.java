package com.exam.dto;

import java.util.List;

public class ExamSubmissionRequest {

    private List<AnswerItem> answers;

    public ExamSubmissionRequest() {
    }

    public List<AnswerItem> getAnswers() {
        return answers;
    }

    public void setAnswers(List<AnswerItem> answers) {
        this.answers = answers;
    }

    public static class AnswerItem {
        private Long questionId;
        private String selectedOption;

        public AnswerItem() {
        }

        public Long getQuestionId() {
            return questionId;
        }

        public String getSelectedOption() {
            return selectedOption;
        }

        public void setQuestionId(Long questionId) {
            this.questionId = questionId;
        }

        public void setSelectedOption(String selectedOption) {
            this.selectedOption = selectedOption;
        }
    }
}
