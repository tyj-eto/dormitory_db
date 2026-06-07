package com.example.dormitory.controller;

import com.example.dormitory.entity.Admin;
import com.example.dormitory.service.AdminService;
import com.example.dormitory.service.impl.DormAllocationServiceImpl;
import com.example.dormitory.service.SwapRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/api")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private DormAllocationServiceImpl dormService;
    @Autowired
    private SwapRequestService swapService;

    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody Map<String,String> p){
        Map<String,Object> res = new HashMap<>();
        Admin admin = adminService.login(p.get("username"),p.get("password"));
        res.put("success",admin!=null);
        res.put("msg",admin!=null?"登录成功":"账号密码错误");
        return res;
    }

    @PostMapping("/first")
    public Map<String,Object> first(){
        boolean ok = dormService.firstLayerAlloc();
        Map<String,Object> map = new HashMap<>();
        map.put("success",ok);
        map.put("msg","第一层【学院/专业/班级/性别】基础分配完成，已自动分配宿舍");
        return map;
    }

    @PostMapping("/second")
    public Map<String,Object> second(){
        boolean ok = dormService.secondLayerMatch();
        Map<String,Object> map = new HashMap<>();
        map.put("success",ok);
        map.put("msg",ok?"第二层问卷智能匹配完成":"执行失败：暂无有效学生问卷");
        return map;
    }

    @PostMapping("/publish")
    public Map<String,Object> publish(){
        boolean ok = dormService.publishResult();
        Map<String,Object> map = new HashMap<>();
        map.put("success",ok);
        map.put("msg",ok?"第三层完成：宿舍结果已公示":"发布失败：请先完成一二层分配");
        return map;
    }

    @GetMapping("/swap/list")
    public Object swapList(){
        return swapService.getAllList();
    }

    @PostMapping("/swap/audit")
    public Map<String,Object> audit(@RequestBody Map<String,Object> p){
        Integer id = Integer.valueOf(p.get("id").toString());
        boolean ok = swapService.audit(id,p.get("status").toString());
        Map<String,Object> map = new HashMap<>();
        map.put("success",ok);
        return map;
    }
}