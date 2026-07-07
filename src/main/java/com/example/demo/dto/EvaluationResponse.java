package com.example.demo.dto;

public class EvaluationResponse{
    private String status;
    private Long candidateId;
    private Long questionId;
    private Integer aiScore;
    private String feedback;

    public String getStatus() {return status; }
    public void setStatus(String status) {this.status = status; }
    public Long getCandidateId() {return candidateId; }
    public void setCandidateId(Long candidateId) { this.candidateId = candidateId; }
    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    public Integer getAiScore() { return aiScore; }
    public void setAiScore(Integer aiScore) { this.aiScore = aiScore; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
}