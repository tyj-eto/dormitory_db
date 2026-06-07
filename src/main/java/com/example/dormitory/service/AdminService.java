package com.example.dormitory.service;
import com.example.dormitory.entity.Admin;

public interface AdminService {
    Admin login(String username, String password);
}