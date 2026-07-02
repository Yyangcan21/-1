package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.SysApi;
import com.ruoyi.teach.mapper.SysApiMapper;
import com.ruoyi.teach.service.ISysApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sys_apis 服务实现
 */
@Service
@RequiredArgsConstructor
public class SysApiServiceImpl implements ISysApiService {

    private final SysApiMapper sysApiMapper;

    @Override
    public List<SysApi> selectApiList(SysApi api) {
        return sysApiMapper.selectApiList(api.getPath(), api.getDescription(), api.getApiGroup(), api.getMethod());
    }

    @Override
    public List<SysApi> selectAllApiList() {
        return sysApiMapper.selectAllApiList();
    }

    @Override
    public SysApi selectApiById(Long id) {
        return sysApiMapper.selectApiById(id);
    }

    @Override
    public int insertApi(SysApi api) {
        return sysApiMapper.insertApi(api);
    }

    @Override
    public int updateApi(SysApi api) {
        if (api.getId() == null) {
            return 0;
        }
        return sysApiMapper.updateApi(api);
    }

    @Override
    public int deleteApiById(Long id) {
        return sysApiMapper.deleteApiById(id);
    }

    @Override
    public int deleteApiByIds(Long[] ids) {
        return sysApiMapper.deleteApiByIds(ids);
    }
}
