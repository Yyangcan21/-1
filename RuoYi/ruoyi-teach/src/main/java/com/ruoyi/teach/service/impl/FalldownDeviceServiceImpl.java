package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.FalldownDevice;
import com.ruoyi.teach.mapper.FalldownDeviceMapper;
import com.ruoyi.teach.service.IFalldownDeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FalldownDeviceServiceImpl implements IFalldownDeviceService {

    private final FalldownDeviceMapper falldownDeviceMapper;

    @Override
    public List<FalldownDevice> findByConditions(String deviceCode, String model, String status,
                                                  Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageSize == null) {
            return Collections.emptyList();
        }
        return falldownDeviceMapper.findByConditions(deviceCode, model, status, pageNum, pageSize);
    }

    @Override
    public FalldownDevice getById(Long id) {
        return falldownDeviceMapper.getById(id);
    }

    @Override
    public int add(FalldownDevice falldownDevice) {
        falldownDevice.setCreateTime(new Date());
        falldownDevice.setFlag("0");
        return falldownDeviceMapper.add(falldownDevice);
    }

    @Override
    public int update(FalldownDevice falldownDevice) {
        falldownDevice.setUpdateTime(new Date());
        return falldownDeviceMapper.update(falldownDevice);
    }

    @Override
    public int deleteById(Long id) {
        return falldownDeviceMapper.deleteById(id);
    }
}
