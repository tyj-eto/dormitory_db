package com.example.dormitory.controller;

import com.example.dormitory.entity.Student;
import com.example.dormitory.entity.StudentQuestionnaire;
import com.example.dormitory.service.QuestionnaireService;
import com.example.dormitory.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpSession;
import java.util.Map;

@RestController
@RequestMapping("/api/questionnaire")
public class QuestionnaireController {
    @Autowired
    private QuestionnaireService quesService;
    @Autowired
    private StudentService studentService;

    @PostMapping("/submit")
    public Map<String,Object> submit(@RequestBody Map<String,Object> data, HttpSession session){
        Student stu = (Student) session.getAttribute("stu");
        if(stu==null) return Map.of("success",false,"msg","未登录");

        // 将 long 转换为 Integer
        Integer time = Integer.parseInt(data.get("fillTime").toString());
        StudentQuestionnaire q = new StudentQuestionnaire();
        q.setStudentId(stu.getStudentId());
        q.setCourseRhythm(data.get("courseRhythm").toString());
        q.setSleepTime(data.get("sleepTime").toString());
        q.setGetUpTime(data.get("getUpTime").toString());
        q.setStayUpHabit(data.get("stayUpHabit").toString());
        q.setSleepDepth(data.get("sleepDepth").toString());
        q.setSoundTolerance(data.get("soundTolerance").toString());
        q.setLightTolerance(data.get("lightTolerance").toString());
        q.setCleanLevel(data.get("cleanLevel").toString());
        q.setHealthWilling(data.get("healthWilling").toString());
        q.setDietHabit(data.get("dietHabit").toString());
        q.setStudyNeed(data.get("studyNeed").toString());
        q.setAloneNeed(data.get("aloneNeed").toString());
        q.setSocialType(data.get("socialType").toString());
        q.setConflictSolve(data.get("conflictSolve").toString());
        q.setSpecialNeed(data.get("specialNeed").toString());
        q.setExerciseHabit(data.get("exerciseHabit").toString());

        // 关键：设置填写时长和有效性（注意类型是 Integer）
        q.setFillTime(time);  // ✅ time 现在是 Integer 类型
        q.setIsValid(time >= 90 ? 1 : 0);  // ✅ 注意方法名是 setIsValid（不是 setInvalid）

        boolean ok = quesService.submit(q);  // ✅ 只传一个参数
        if(ok){
            studentService.updateQuesStatus(stu.getStudentId(), 1);
            String msg = time < 90 ? "问卷过快，标记无效" : "问卷提交成功";
            return Map.of("success", true, "msg", msg);
        }
        return Map.of("success", false, "msg", "提交失败");
    }
}