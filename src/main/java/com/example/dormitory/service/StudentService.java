package com.example.dormitory.service;
import com.example.dormitory.entity.Student;
import java.util.List;

public interface StudentService {
    Student login(String studentId, String name);
    List<Student> getRoommates(String dormNumber);
    void updateQuesStatus(String studentId, Integer status);
}