package com.example.dormitory.service;
import com.example.dormitory.entity.StudentQuestionnaire;

public interface QuestionnaireService {
    boolean submit(StudentQuestionnaire questionnaire);
}