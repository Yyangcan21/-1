package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.FalldownDevice;
import com.ruoyi.teach.mapper.FalldownDeviceMapper;
import com.ruoyi.teach.mapper.FalldownLocationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/device/location")
public class FalldownLocationController extends TeachBaseController {

    private final FalldownLocationMapper locationMapper;
    private final FalldownDeviceMapper deviceMapper;

    @GetMapping("/list")
    public AjaxResult list() {
        // 优先从设备表查有坐标的设备；如果设备表没有坐标数据，回退到 location 表
        List<FalldownDevice> devices = deviceMapper.findAllWithLocation();
        if (devices != null && !devices.isEmpty()) {
            return AjaxResult.success(devices);
        }
        return AjaxResult.success(locationMapper.findAll());
    }
}
