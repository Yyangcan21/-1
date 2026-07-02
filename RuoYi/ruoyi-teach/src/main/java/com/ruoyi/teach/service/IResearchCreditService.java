package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.ResearchCredit;
import java.util.List;

public interface IResearchCreditService {
    List<ResearchCredit> findByConditions(String studentNo, String studentName, String year);
    ResearchCredit getById(Long id);
    int add(ResearchCredit credit);
    int update(ResearchCredit credit);
    int deleteById(Long id);
}
