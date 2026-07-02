package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.RadarRawdata;
import com.ruoyi.teach.service.IRadarRawdataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/radardata/rawdata")
public class RadarRawdataController extends TeachBaseController {

    private final IRadarRawdataService service;

    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "DeviceCode", required = false) String deviceCode,
            @RequestParam(value = "DataType", required = false) String dataType,
            @RequestParam(value = "Status", required = false) String status,
            @RequestParam(value = "pageNum", required = false) Integer pageNum,
            @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        startPage(pageNum, pageSize);
        return getPagedData(service.findByConditions(deviceCode, dataType, status), pageNum, pageSize);
    }

    @PostMapping("/add")
    public AjaxResult add(@RequestBody RadarRawdata rawdata) {
        return service.add(rawdata) > 0 ? AjaxResult.success("新增成功") : AjaxResult.error("新增失败");
    }

    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody Long id) {
        return service.deleteById(id) > 0 ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }
}
