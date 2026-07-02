package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.RadarRawdata;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface RadarRawdataMapper {
    List<RadarRawdata> findByConditions(@Param("deviceCode") String deviceCode,
                                        @Param("dataType") String dataType,
                                        @Param("status") String status);
    RadarRawdata getById(@Param("id") Long id);
    int add(RadarRawdata rawdata);
    int deleteById(@Param("id") Long id);
}
