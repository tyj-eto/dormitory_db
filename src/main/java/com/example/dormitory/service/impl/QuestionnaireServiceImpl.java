package com.example.dormitory.service.impl;

import com.example.dormitory.entity.StudentQuestionnaire;
import com.example.dormitory.mapper.QuestionnaireMapper;
import com.example.dormitory.service.QuestionnaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuestionnaireServiceImpl implements QuestionnaireService {

    @Autowired
    private QuestionnaireMapper questionnaireMapper;

    @Override
    public boolean submit(StudentQuestionnaire questionnaire) {
        // Controller 已经设置了 fillTime 和 isValid，这里直接插入
        return questionnaireMapper.insertQuestionnaire(questionnaire) > 0;
    }
}