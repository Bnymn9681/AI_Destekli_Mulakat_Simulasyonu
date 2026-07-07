package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.AnswerRecord;
import com.example.demo.repository.AnswerRecordRepository;

@Service
public class InterviewService {
    @Autowired
    private AnswerRecordRepository answerRepository;

    public AnswerRecord evaluateAndSaveAnswer( Long candidateId, Long questionId, String answerText) {

        int aiScore = 40;
        String feedback = "Yanitiniz yetersiz";
        
        String lowerCaseAnswer = answerText.toLowerCase();

        if( lowerCaseAnswer.contains("kapsulleme") ||
            lowerCaseAnswer.contains("encapsulatiion") ||
            lowerCaseAnswer.contains("polymorphism")) {

                aiScore = 85;
                feedback = "Tebrikler, cevabiniz dogru.";
            }
        
        AnswerRecord record = new AnswerRecord();
        record.setCandidateId(candidateId);
        record.setQuestionId(questionId);
        record.setGivenAnswer(answerText);
        record.setAiScore(aiScore);
        record.setAiFeedback(feedback);

        return answerRepository.save(record);

    }
}