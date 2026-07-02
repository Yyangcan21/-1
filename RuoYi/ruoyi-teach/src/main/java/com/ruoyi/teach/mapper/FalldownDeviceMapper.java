package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.FalldownDevice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FalldownDeviceMapper {

    List<FalldownDevice> findByConditions(
            @Param("deviceCode") String deviceCode,
            @Param("model") String model,
            @Param("status") String status,
            @Param("pageNum") Integer pageNum,
            @Param("pageSize") Integer pageSize
    );

    FalldownDevice getById(@Param("id") Long id);

    int add(FalldownDevice falldownDevice);

    int update(FalldownDevice falldownDevice);

    int deleteById(@Param("id") Long id);

    /** 查询所有有坐标的设备（用于地图展示） */
    List<FalldownDevice> findAllWithLocation();
}
