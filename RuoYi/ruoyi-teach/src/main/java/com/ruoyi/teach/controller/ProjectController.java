package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.TeachProjectInfo;
import com.ruoyi.teach.service.ITeachProjectInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 项目信息 Controller
 * 接口路径: /ProjectInfo
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/ProjectInfo")
public class ProjectController extends TeachBaseController {

    private final ITeachProjectInfoService projectInfoService;

    /**
     * 查询项目列表（分页）
     * GET /ProjectInfo/list?pageNum=1&pageSize=20&prjName=xx
     */
    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "pageNum", required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", required = false, defaultValue = "10") Integer pageSize,
            @RequestParam(value = "prjName", required = false) String prjName,
            @RequestParam(value = "prjCode", required = false) String prjCode,
            @RequestParam(value = "manager", required = false) String manager,
            @RequestParam(value = "prjStatus", required = false) String prjStatus
    ) {
        startPage(pageNum, pageSize);
        List<TeachProjectInfo> list = projectInfoService.findByConditions(prjName, prjCode, manager, prjStatus);
        return getPagedData(list, pageNum, pageSize);
    }

    /**
     * 新增项目
     * POST /ProjectInfo/add
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody TeachProjectInfo project) {
        int rows = projectInfoService.addProject(project);
        return rows > 0 ? success(rows) : error("新增失败");
    }

    /**
     * 修改项目
     * POST /ProjectInfo/update
     */
    @PostMapping("/update")
    public AjaxResult update(@RequestBody TeachProjectInfo project) {
        if (project.getId() == null) {
            return error("id 不能为空");
        }
        int rows = projectInfoService.updateProject(project);
        return rows > 0 ? success(rows) : error("修改失败");
    }

    /**
     * 删除项目（软删除）
     * POST /ProjectInfo/delete
     * body: [1, 2, 3]
     */
    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return error("ids 不能为空");
        }
        int rows = projectInfoService.deleteProjectByIds(ids);
        return success(rows);
    }

    /**
     * 根据ID查询项目详情
     * GET /ProjectInfo/getById?id=1
     */
    @GetMapping("/getById")
    public AjaxResult getById(@RequestParam Integer id) {
        TeachProjectInfo info = projectInfoService.selectProjectById(id);
        return info != null ? success(info) : error("项目不存在");
    }

    /**
     * 项目统计看板数据
     * GET /ProjectInfo/statistics
     * 返回：项目总数、各状态分布、最近5个项目
     */
    @GetMapping("/statistics")
    public AjaxResult statistics() {
        Map<String, Object> result = new HashMap<>();
        // 项目总数
        result.put("total", projectInfoService.getTotalCount());
        // 各状态统计
        List<Map<String, Object>> statusStats = projectInfoService.getStatusStatistics();
        result.put("statusStats", statusStats);
        // 最近5个项目
        List<TeachProjectInfo> recentProjects = projectInfoService.getRecentProjects(5);
        result.put("recentProjects", recentProjects);
        return success(result);
    }

}
