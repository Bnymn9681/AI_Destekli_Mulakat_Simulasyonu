package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "answer_records")
public class AnswerRecord{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long candidateId;
    private Long questionId;

    @Column(columnDefinition = "TEXT")
    private String givenAnswer;

    private Integer aiScore;

    @Column(columnDefinition = "TEXT")
    private String aiFeedback;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public Long getCandidateId() {return candidateId;}
    public void setCandidateId(Long candidateId) {this.candidateId = candidateId;}
    public Long getQuestionId() {return questionId;}
    public void setQuestionId(Long questionId) { this.questionId = questionId;}
    public String getGivenAnswer() {return givenAnswer;}
    public void setGivenAnswer(String givenAnswer) { this.givenAnswer = givenAnswer; }
    public Integer getAiScore() { return aiScore; }
    public void setAiScore(Integer aiScore) { this.aiScore = aiScore; }
    public String getAiFeedback() { return aiFeedback;}
    public void setAiFeedback(String aiFeedback) { this.aiFeedback = aiFeedback;}
}