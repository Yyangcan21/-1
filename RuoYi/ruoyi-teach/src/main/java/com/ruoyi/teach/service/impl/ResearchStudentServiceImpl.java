package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.ResearchStudent;
import com.ruoyi.teach.mapper.ResearchStudentMapper;
import com.ruoyi.teach.service.IResearchStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResearchStudentServiceImpl implements IResearchStudentService {
    private final ResearchStudentMapper mapper;

    @Override public List<ResearchStudent> findByConditions(String studentNo, String studentName, String status) {
        return mapper.findByConditions(studentNo, studentName, status);
    }
    @Override public ResearchStudent getById(Long id) { return mapper.getById(id); }
    @Override public int add(ResearchStudent student) { student.setCreateTime(new Date()); return mapper.add(student); }
    @Override public int update(ResearchStudent student) { student.setUpdateTime(new Date()); return mapper.update(student); }
    @Override public int deleteById(Long id) { return mapper.deleteById(id); }
}
