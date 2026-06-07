package com.example.dormitory.entity;
import lombok.Data;

@Data
public class Dormitory {
    private String dormNumber;
    private String building;
    private Integer floor;
    private Integer maxBed;
    private Integer usedBed;
    private String gender;
}