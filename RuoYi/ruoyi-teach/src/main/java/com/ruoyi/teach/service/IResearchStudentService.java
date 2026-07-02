package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.ResearchStudent;
import java.util.List;

public interface IResearchStudentService {
    List<ResearchStudent> findByConditions(String studentNo, String studentName, String status);
    ResearchStudent getById(Long id);
    int add(ResearchStudent student);
    int update(ResearchStudent student);
    int deleteById(Long id);
}
