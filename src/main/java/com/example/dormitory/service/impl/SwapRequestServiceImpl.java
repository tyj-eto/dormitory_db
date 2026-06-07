package com.example.dormitory.service.impl;
import com.example.dormitory.entity.SwapRequest;
import com.example.dormitory.mapper.SwapRequestMapper;
import com.example.dormitory.service.SwapRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SwapRequestServiceImpl implements SwapRequestService {
    @Autowired
    private SwapRequestMapper swapRequestMapper;

    @Override
    public boolean apply(SwapRequest request) {
        request.setStatus("pending");
        return swapRequestMapper.insertSwapRequest(request) > 0;
    }

    @Override
    public List<SwapRequest> getMyList(String studentId) {
        return swapRequestMapper.selectByStudentId(studentId);
    }

    @Override
    public List<SwapRequest> getAllList() {
        return swapRequestMapper.selectAll();
    }

    @Override
    public boolean audit(Integer id, String status) {
        return swapRequestMapper.updateStatus(id, status) > 0;
    }
}