package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.RadarRawdata;
import java.util.List;

public interface IRadarRawdataService {
    List<RadarRawdata> findByConditions(String deviceCode, String dataType, String status);
    RadarRawdata getById(Long id);
    int add(RadarRawdata rawdata);
    int deleteById(Long id);
}
