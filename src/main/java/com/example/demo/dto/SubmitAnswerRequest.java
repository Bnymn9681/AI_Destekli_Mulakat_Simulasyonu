package com.example.demo.dto;

public class SubmitAnswerRequest {
    private Long candidateId;
    private Long questionId;
    private String answerText;

    public Long getCandidateId() {return candidateId; }
    public void setCandidateId(Long candidateId) {this.candidateId = candidateId; }
    public Long getQuestionId() {return questionId; }
    public void setQuestionId(Long questionId) {this.questionId = questionId; }
    public String getAnswerText() {return answerText; }
    public void setAnswerText(String answerText) {this.answerText = answerText; }
}