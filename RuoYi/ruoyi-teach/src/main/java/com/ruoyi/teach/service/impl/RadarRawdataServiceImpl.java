package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.RadarRawdata;
import com.ruoyi.teach.mapper.RadarRawdataMapper;
import com.ruoyi.teach.service.IRadarRawdataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RadarRawdataServiceImpl implements IRadarRawdataService {
    private final RadarRawdataMapper mapper;

    @Override public List<RadarRawdata> findByConditions(String deviceCode, String dataType, String status) {
        return mapper.findByConditions(deviceCode, dataType, status);
    }
    @Override public RadarRawdata getById(Long id) { return mapper.getById(id); }
    @Override public int add(RadarRawdata rawdata) { rawdata.setCreateTime(new Date()); return mapper.add(rawdata); }
    @Override public int deleteById(Long id) { return mapper.deleteById(id); }
}
