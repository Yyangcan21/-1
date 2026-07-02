package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.TeachProjectInfo;

import java.util.List;
import java.util.Map;

public interface ITeachProjectInfoService {

    /**
     * 查询项目列表（不分页，由 PageHelper 在调用层控制）
     */
    List<TeachProjectInfo> findByConditions(String prjName, String prjCode, String manager, String prjStatus);

    /**
     * 新增项目
     */
    int addProject(TeachProjectInfo project);

    /**
     * 修改项目
     */
    int updateProject(TeachProjectInfo project);

    /**
     * 批量删除项目
     */
    int deleteProjectByIds(List<Integer> ids);

    /**
     * 根据ID查询
     */
    TeachProjectInfo selectProjectById(Integer id);

    /**
     * 获取项目状态统计
     */
    List<Map<String, Object>> getStatusStatistics();

    /**
     * 获取最近项目列表
     */
    List<TeachProjectInfo> getRecentProjects(int limit);

    /**
     * 获取项目总数
     */
    int getTotalCount();

}
