package com.example.dormitory.mapper;
import com.example.dormitory.entity.Admin;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminMapper {
    Admin login(@Param("username") String username, @Param("password") String password);
}