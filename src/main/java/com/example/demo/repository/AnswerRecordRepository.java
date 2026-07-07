package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.AnswerRecord;

public interface AnswerRecordRepository extends JpaRepository<AnswerRecord, Long> {
    
}