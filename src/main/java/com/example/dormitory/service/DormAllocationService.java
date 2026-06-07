package com.example.dormitory.service;

public interface DormAllocationService {
    boolean firstLayerAlloc();
    boolean secondLayerMatch();
    boolean publishResult();
}