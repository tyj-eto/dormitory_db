package com.example.dormitory.entity;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class StudentQuestionnaire {
    private Integer id;
    private String studentId;
    private String courseRhythm;
    private String sleepTime;
    private String getUpTime;
    private String stayUpHabit;
    private String sleepDepth;
    private String soundTolerance;
    private String lightTolerance;
    private String cleanLevel;
    private String healthWilling;
    private String dietHabit;
    private String studyNeed;
    private String aloneNeed;
    private String socialType;
    private String conflictSolve;
    private String specialNeed;
    private String exerciseHabit;
    private Integer fillTime;
    private Integer isValid;
    private LocalDateTime createTime;
}