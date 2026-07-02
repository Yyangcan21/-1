package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.teach.domain.entity.SysApi;
import com.ruoyi.teach.service.ISysApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 系统API管理 Controller
 * 接口路径: /system/api
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/system/api")
public class SysApiController extends BaseController {

    private final ISysApiService sysApiService;

    /**
     * 查询API列表（分页）
     * GET /system/api/list
     */
    @PreAuthorize("@ss.hasPermi('system:api:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysApi api) {
        startPage();
        List<SysApi> list = sysApiService.selectApiList(api);
        return getDataTable(list);
    }

    /**
     * 查询所有API（不分页，用于树形结构）
     * GET /system/api/all
     */
    @PreAuthorize("@ss.hasPermi('system:api:list')")
    @GetMapping("/all")
    public AjaxResult all() {
        List<SysApi> list = sysApiService.selectAllApiList();
        return success(list);
    }

    /**
     * 根据ID查询API详情
     * GET /system/api/:id
     */
    @PreAuthorize("@ss.hasPermi('system:api:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id) {
        return success(sysApiService.selectApiById(id));
    }

    /**
     * 新增API
     * POST /system/api
     */
    @PreAuthorize("@ss.hasPermi('system:api:add')")
    @PostMapping
    public AjaxResult add(@RequestBody SysApi api) {
        return toAjax(sysApiService.insertApi(api));
    }

    /**
     * 修改API
     * PUT /system/api
     */
    @PreAuthorize("@ss.hasPermi('system:api:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody SysApi api) {
        return toAjax(sysApiService.updateApi(api));
    }

    /**
     * 删除API
     * DELETE /system/api/:id
     */
    @PreAuthorize("@ss.hasPermi('system:api:delete')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(sysApiService.deleteApiByIds(ids));
    }

    /**
     * 获取角色API权限路径（Casbin用）
     * GET /system/api/getPolicyPathByRoleId?roleId=1
     */
    @PreAuthorize("@ss.hasPermi('system:api:list')")
    @GetMapping("/getPolicyPathByRoleId")
    public AjaxResult getPolicyPathByRoleId(@RequestParam Long roleId) {
        // 根据角色ID查询该角色拥有的API权限
        // 这里需要联表查询 casbin_rule，暂时返回空列表
        return success();
    }
}
