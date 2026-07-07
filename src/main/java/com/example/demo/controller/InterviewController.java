package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.EvaluationResponse;
import com.example.demo.dto.SubmitAnswerRequest;
import com.example.demo.entity.AnswerRecord;
import com.example.demo.services.InterviewService;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {
    
    @Autowired
    private InterviewService interviewService;

    @PostMapping("/submit")
    public EvaluationResponse submitAnswer(@RequestBody SubmitAnswerRequest request) {
        AnswerRecord savedRecord = interviewService.evaluateAndSaveAnswer(
            request.getCandidateId(),
            request.getQuestionId(),
            request.getAnswerText()
        );

        EvaluationResponse response = new EvaluationResponse();
        response.setStatus("success"); 
        response.setCandidateId(savedRecord.getCandidateId());
        response.setQuestionId(savedRecord.getQuestionId());
        response.setAiScore(savedRecord.getAiScore()); 
        response.setFeedback(savedRecord.getAiFeedback());

        return response;
    }


}