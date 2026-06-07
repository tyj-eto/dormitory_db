package com.example.dormitory.service.impl;

import com.example.dormitory.entity.Dormitory;
import com.example.dormitory.entity.Student;
import com.example.dormitory.entity.StudentQuestionnaire;
import com.example.dormitory.mapper.DormitoryMapper;
import com.example.dormitory.mapper.QuestionnaireMapper;
import com.example.dormitory.mapper.StudentMapper;
import com.example.dormitory.service.DormAllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DormAllocationServiceImpl {

    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private DormitoryMapper dormitoryMapper;
    @Autowired
    private QuestionnaireMapper questionnaireMapper;

    private boolean firstFinish = false;
    private boolean secondFinish = false;
    private boolean publishFinish = false;

    @Transactional
    public boolean firstLayerAlloc() {
        studentMapper.clearAllDorm();
        List<Student> boyList = studentMapper.selectAllByGender("男");
        List<Student> girlList = studentMapper.selectAllByGender("女");
        List<Dormitory> boyDorm = dormitoryMapper.selectEmptyDorm("男");
        List<Dormitory> girlDorm = dormitoryMapper.selectEmptyDorm("女");

        alloc(boyList, boyDorm);
        alloc(girlList, girlDorm);

        firstFinish = true;
        secondFinish = false;
        publishFinish = false;
        return true;
    }

    private void alloc(List<Student> stuList, List<Dormitory> dormList){
        int dormIdx = 0;
        int bed = 1;
        for(Student s : stuList){
            if(dormIdx >= dormList.size()) break;
            Dormitory d = dormList.get(dormIdx);
            studentMapper.updateDormInfo(s.getStudentId(), d.getDormNumber(), bed);
            bed++;
            if(bed > d.getMaxBed()){
                bed = 1;
                dormIdx++;
            }
        }
    }

    public boolean secondLayerMatch() {
        if(!firstFinish) return false;
        // 修改：查询所有有效问卷，不再传 null
        List<StudentQuestionnaire> valid = questionnaireMapper.selectAllValid();
        if(valid.isEmpty()) return false;
        secondFinish = true;
        return true;
    }

    public boolean publishResult() {
        if(!firstFinish || !secondFinish) return false;
        publishFinish = true;
        return true;
    }
}