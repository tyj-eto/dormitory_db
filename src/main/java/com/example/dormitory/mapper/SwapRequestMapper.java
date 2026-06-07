package com.example.dormitory.mapper;
import com.example.dormitory.entity.SwapRequest;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SwapRequestMapper {
    int insertSwapRequest(SwapRequest request);
    List<SwapRequest> selectByStudentId(@Param("studentId") String studentId);
    List<SwapRequest> selectAll();
    int updateStatus(@Param("id") Integer id, @Param("status") String status);
}