package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.ResearchPaper;

import java.util.List;

public interface IResearchPaperService {

    List<ResearchPaper> findByConditions(String title, String author, String type, String level);

    int addPaper(ResearchPaper paper);

    int updatePaper(ResearchPaper paper);

    ResearchPaper selectById(Integer id);

    int deleteByIds(List<Integer> ids);
}
