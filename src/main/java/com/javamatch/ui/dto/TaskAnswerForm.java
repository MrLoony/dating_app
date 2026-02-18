package com.javamatch.ui.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TaskAnswerForm {

    @NotBlank
    @Size(max = 100)
    private String submittedAnswer;

    public String normalized() {
        return submittedAnswer == null ? "" : submittedAnswer.trim();
    }

    public String getSubmittedAnswer() {
        return submittedAnswer;
    }

    public void setSubmittedAnswer(String submittedAnswer) {
        this.submittedAnswer = submittedAnswer;
    }
}
