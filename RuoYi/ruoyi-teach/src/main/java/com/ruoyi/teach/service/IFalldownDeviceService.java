package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.FalldownDevice;

import java.util.List;

public interface IFalldownDeviceService {

    List<FalldownDevice> findByConditions(
            String deviceCode,
            String model,
            String status,
            Integer pageNum,
            Integer pageSize
    );

    FalldownDevice getById(Long id);

    int add(FalldownDevice falldownDevice);

    int update(FalldownDevice falldownDevice);

    int deleteById(Long id);
}
