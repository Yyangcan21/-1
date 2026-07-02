package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.SysApi;
import java.util.List;

/**
 * sys_apis 服务接口
 */
public interface ISysApiService {

    /**
     * 分页条件查询
     */
    List<SysApi> selectApiList(SysApi api);

    /**
     * 查询所有 API（不分页）
     */
    List<SysApi> selectAllApiList();

    /**
     * 根据ID查询
     */
    SysApi selectApiById(Long id);

    /**
     * 新增
     */
    int insertApi(SysApi api);

    /**
     * 修改
     */
    int updateApi(SysApi api);

    /**
     * 删除（软删除）
     */
    int deleteApiById(Long id);

    /**
     * 批量删除
     */
    int deleteApiByIds(Long[] ids);
}
