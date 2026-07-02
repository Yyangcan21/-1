package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.TeachProjectInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TeachProjectInfoMapper {

    /**
     * 分页查询项目列表
     */
    List<TeachProjectInfo> findByConditions(
            @Param("prjName") String prjName,
            @Param("prjCode") String prjCode,
            @Param("manager") String manager,
            @Param("prjStatus") String prjStatus
    );

    /**
     * 新增项目
     */
    int insertProject(TeachProjectInfo project);

    /**
     * 修改项目
     */
    int updateProject(TeachProjectInfo project);

    /**
     * 批量删除项目（软删除，设置 DeleteTime）
     */
    int deleteProjectByIds(@Param("ids") List<Integer> ids);

    /**
     * 根据ID查询单个项目
     */
    TeachProjectInfo selectProjectById(@Param("id") Integer id);

    /**
     * 统计各状态项目数量
     */
    List<Map<String, Object>> countByStatus();

    /**
     * 统计最近N条项目（按创建时间倒序）
     */
    List<TeachProjectInfo> selectRecentProjects(@Param("limit") int limit);

    /**
     * 统计项目总数
     */
    int countTotal();

}
