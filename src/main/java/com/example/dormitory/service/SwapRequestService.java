package com.example.dormitory.service;
import com.example.dormitory.entity.SwapRequest;
import java.util.List;

public interface SwapRequestService {
    boolean apply(SwapRequest request);
    List<SwapRequest> getMyList(String studentId);
    List<SwapRequest> getAllList();
    boolean audit(Integer id, String status);
}