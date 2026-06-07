package com.example.dormitory.mapper;

import com.example.dormitory.entity.StudentQuestionnaire;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface QuestionnaireMapper {

    int insertQuestionnaire(StudentQuestionnaire questionnaire);

    StudentQuestionnaire selectByStudentId(@Param("studentId") String studentId);

    List<StudentQuestionnaire> selectValidByClass(@Param("college") String college,
                                                  @Param("major") String major,
                                                  @Param("className") String className);

    // 新增：查询所有有效问卷
    List<StudentQuestionnaire> selectAllValid();
}