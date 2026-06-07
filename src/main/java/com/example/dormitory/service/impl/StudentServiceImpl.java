package com.example.dormitory.service.impl;
import com.example.dormitory.entity.Student;
import com.example.dormitory.mapper.StudentMapper;
import com.example.dormitory.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public Student login(String studentId, String name) {
        return studentMapper.login(studentId, name);
    }

    @Override
    public List<Student> getRoommates(String dormNumber) {
        return studentMapper.selectRoommates(dormNumber);
    }

    @Override
    public void updateQuesStatus(String studentId, Integer status) {
        studentMapper.updateQuestionnaireStatus(studentId, status);
    }
}