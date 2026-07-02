package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.SysApi;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * sys_apis 表 Mapper
 */
@Mapper
public interface SysApiMapper {

    /**
     * 分页条件查询 API 列表
     */
    List<SysApi> selectApiList(
            @Param("path") String path,
            @Param("description") String description,
            @Param("apiGroup") String apiGroup,
            @Param("method") String method
    );

    /**
     * 根据ID查询 API
     */
    SysApi selectApiById(@Param("id") Long id);

    /**
     * 新增 API
     */
    int insertApi(SysApi api);

    /**
     * 修改 API
     */
    int updateApi(SysApi api);

    /**
     * 删除 API（软删除，设置 delete_time）
     */
    int deleteApiById(@Param("id") Long id);

    /**
     * 批量删除 API
     */
    int deleteApiByIds(@Param("ids") Long[] ids);

    /**
     * 查询所有 API（不分页，用于树形结构）
     */
    List<SysApi> selectAllApiList();
}
