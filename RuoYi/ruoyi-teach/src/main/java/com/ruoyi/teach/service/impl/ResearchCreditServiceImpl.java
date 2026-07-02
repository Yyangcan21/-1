package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.ResearchCredit;
import com.ruoyi.teach.mapper.ResearchCreditMapper;
import com.ruoyi.teach.service.IResearchCreditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResearchCreditServiceImpl implements IResearchCreditService {
    private final ResearchCreditMapper mapper;

    @Override public List<ResearchCredit> findByConditions(String studentNo, String studentName, String year) {
        return mapper.findByConditions(studentNo, studentName, year);
    }
    @Override public ResearchCredit getById(Long id) { return mapper.getById(id); }
    @Override public int add(ResearchCredit credit) { credit.setCreateTime(new Date()); return mapper.add(credit); }
    @Override public int update(ResearchCredit credit) { credit.setUpdateTime(new Date()); return mapper.update(credit); }
    @Override public int deleteById(Long id) { return mapper.deleteById(id); }
}
