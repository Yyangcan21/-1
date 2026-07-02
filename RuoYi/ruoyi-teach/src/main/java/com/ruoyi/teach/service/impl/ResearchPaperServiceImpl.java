package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.ResearchPaper;
import com.ruoyi.teach.mapper.ResearchPaperMapper;
import com.ruoyi.teach.service.IResearchPaperService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResearchPaperServiceImpl implements IResearchPaperService {

    private final ResearchPaperMapper researchPaperMapper;

    @Override
    public List<ResearchPaper> findByConditions(String title, String author, String type, String level) {
        return researchPaperMapper.findByConditions(title, author, type, level);
    }

    @Override
    public int addPaper(ResearchPaper paper) {
        return researchPaperMapper.insertPaper(paper);
    }

    @Override
    public int updatePaper(ResearchPaper paper) {
        return researchPaperMapper.updatePaper(paper);
    }

    @Override
    public ResearchPaper selectById(Integer id) {
        return researchPaperMapper.selectById(id);
    }

    @Override
    public int deleteByIds(List<Integer> ids) {
        return researchPaperMapper.deleteByIds(ids);
    }
}
