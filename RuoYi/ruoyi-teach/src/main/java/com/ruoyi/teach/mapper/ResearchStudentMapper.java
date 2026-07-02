package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.ResearchStudent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ResearchStudentMapper {
    List<ResearchStudent> findByConditions(@Param("studentNo") String studentNo,
                                           @Param("studentName") String studentName,
                                           @Param("status") String status);
    ResearchStudent getById(@Param("id") Long id);
    int add(ResearchStudent student);
    int update(ResearchStudent student);
    int deleteById(@Param("id") Long id);
}
