package com.example.dormitory.entity;
import lombok.Data;

@Data
public class Student {
    private String studentId;
    private String name;
    private String gender;
    private String college;
    private String major;
    private String className;
    private String dormNumber;
    private Integer bedNumber;
    private Integer hasQuestionnaire;
}