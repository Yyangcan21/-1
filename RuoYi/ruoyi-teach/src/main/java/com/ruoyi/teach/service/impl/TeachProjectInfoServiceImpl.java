package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.TeachProjectInfo;
import com.ruoyi.teach.mapper.TeachProjectInfoMapper;
import com.ruoyi.teach.service.ITeachProjectInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TeachProjectInfoServiceImpl implements ITeachProjectInfoService {

    private final TeachProjectInfoMapper teachProjectInfoMapper;

    @Override
    public List<TeachProjectInfo> findByConditions(String prjName, String prjCode, String manager, String prjStatus) {
        return teachProjectInfoMapper.findByConditions(prjName, prjCode, manager, prjStatus);
    }

    @Override
    public int addProject(TeachProjectInfo project) {
        project.setCreateTime(new Date());
        project.setUpdateTime(new Date());
        return teachProjectInfoMapper.insertProject(project);
    }

    @Override
    public int updateProject(TeachProjectInfo project) {
        project.setUpdateTime(new Date());
        return teachProjectInfoMapper.updateProject(project);
    }

    @Override
    public int deleteProjectByIds(List<Integer> ids) {
        return teachProjectInfoMapper.deleteProjectByIds(ids);
    }

    @Override
    public TeachProjectInfo selectProjectById(Integer id) {
        return teachProjectInfoMapper.selectProjectById(id);
    }

    @Override
    public List<Map<String, Object>> getStatusStatistics() {
        return teachProjectInfoMapper.countByStatus();
    }

    @Override
    public List<TeachProjectInfo> getRecentProjects(int limit) {
        return teachProjectInfoMapper.selectRecentProjects(limit);
    }

    @Override
    public int getTotalCount() {
        return teachProjectInfoMapper.countTotal();
    }
}
