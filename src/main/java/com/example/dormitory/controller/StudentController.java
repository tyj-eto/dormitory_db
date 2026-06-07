package com.example.dormitory.controller;

import com.example.dormitory.entity.Student;
import com.example.dormitory.entity.SwapRequest;
import com.example.dormitory.service.StudentService;
import com.example.dormitory.service.SwapRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @Autowired
    private SwapRequestService swapService;

    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody Map<String,String> p, HttpSession session){
        Map<String,Object> res = new HashMap<>();
        Student stu = studentService.login(p.get("studentId"),p.get("name"));
        if(stu!=null){
            session.setAttribute("stu",stu);
            res.put("success",true);
            res.put("student",stu);
        }else{
            res.put("success",false);
            res.put("msg","学号或姓名错误");
        }
        return res;
    }

    @GetMapping("/info")
    public Object info(HttpSession session){
        Student stu = (Student) session.getAttribute("stu");
        return stu==null?Map.of("msg","未登录"):stu;
    }

    @GetMapping("/roommates")
    public List<Student> room(HttpSession session){
        Student stu = (Student) session.getAttribute("stu");
        if(stu==null || stu.getDormNumber()==null) return List.of();
        return studentService.getRoommates(stu.getDormNumber());
    }

    @PostMapping("/swap/apply")
    public Map<String,Object> apply(@RequestBody SwapRequest req, HttpSession session){
        Map<String,Object> map = new HashMap<>();
        Student stu = (Student) session.getAttribute("stu");
        if(stu==null){
            map.put("success",false);
            return map;
        }
        req.setStudentId(stu.getStudentId());
        req.setStudentName(stu.getName());
        map.put("success",swapService.apply(req));
        return map;
    }

    @GetMapping("/swap/my")
    public List<SwapRequest> mySwap(HttpSession session){
        Student stu = (Student) session.getAttribute("stu");
        return stu==null?List.of():swapService.getMyList(stu.getStudentId());
    }
}