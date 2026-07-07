package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "questions")

public class InterviewQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public String questionText;
    public String difficultyLevel;

    public Long getId() {return id; }
    public void setId(Long id) {this.id = id; }
    public String getQuestionText() {return questionText; }
    public void setQuestionText(String questionText) {this.questionText = questionText; }
    public String getDifficultyLevel() {return difficultyLevel; }
    public void setDifficultyLevel(String difficultyLevel) {this.difficultyLevel = difficultyLevel; }
}