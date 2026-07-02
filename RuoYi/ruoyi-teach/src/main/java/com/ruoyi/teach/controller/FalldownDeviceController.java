package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.FalldownDevice;
import com.ruoyi.teach.service.IFalldownDeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/device/falldowndevice")
public class FalldownDeviceController extends TeachBaseController {

    private final IFalldownDeviceService falldownDeviceService;

    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "DeviceCode", required = false) String deviceCode,
            @RequestParam(value = "Model", required = false) String model,
            @RequestParam(value = "Status", required = false) String status,
            @RequestParam(value = "pageNum", required = false) Integer pageNum,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {
        startPage(pageNum, pageSize);
        return getPagedData(
                falldownDeviceService.findByConditions(deviceCode, model, status, pageNum, pageSize),
                pageNum,
                pageSize
        );
    }

    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("Id") Long id) {
        FalldownDevice device = falldownDeviceService.getById(id);
        if (device == null) {
            return AjaxResult.error("设备不存在");
        }
        return AjaxResult.success(device);
    }

    @PostMapping("/add")
    public AjaxResult add(@RequestBody FalldownDevice falldownDevice) {
        int rows = falldownDeviceService.add(falldownDevice);
        return rows > 0 ? AjaxResult.success("新增成功") : AjaxResult.error("新增失败");
    }

    @PostMapping("/update")
    public AjaxResult update(@RequestBody FalldownDevice falldownDevice) {
        int rows = falldownDeviceService.update(falldownDevice);
        return rows > 0 ? AjaxResult.success("更新成功") : AjaxResult.error("更新失败");
    }

    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody Long id) {
        int rows = falldownDeviceService.deleteById(id);
        return rows > 0 ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }
}
