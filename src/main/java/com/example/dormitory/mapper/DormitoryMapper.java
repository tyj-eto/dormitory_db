package com.example.dormitory.mapper;
import com.example.dormitory.entity.Dormitory;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DormitoryMapper {
    List<Dormitory> selectEmptyDorm(@Param("gender") String gender);
    int updateUsedBed(@Param("dormNumber") String dormNumber, @Param("usedBed") Integer usedBed);
}