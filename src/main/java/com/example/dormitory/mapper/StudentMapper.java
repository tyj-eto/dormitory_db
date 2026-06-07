package com.example.dormitory.mapper;
import com.example.dormitory.entity.Student;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentMapper {
    Student login(@Param("studentId") String studentId, @Param("name") String name);
    List<Student> selectRoommates(@Param("dormNumber") String dormNumber);
    int updateDormInfo(@Param("stuId") String stuId,@Param("dormNum") String dormNum,@Param("bed") Integer bed);
    int updateStudent(Student student);
    List<Student> selectByClassGender(@Param("college") String college,@Param("major") String major,@Param("className") String className,@Param("gender") String gender);
    int updateQuestionnaireStatus(@Param("studentId") String studentId, @Param("status") Integer status);
    List<Student> selectAllByGender(@Param("gender") String gender);
    void clearAllDorm();
}