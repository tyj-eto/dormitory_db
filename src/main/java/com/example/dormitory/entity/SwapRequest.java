package com.example.dormitory.entity;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SwapRequest {
    private Integer id;
    private String studentId;
    private String studentName;
    private String oldDorm;
    private String targetDorm;
    private String reason;
    private String status;
    private LocalDateTime createTime;
}