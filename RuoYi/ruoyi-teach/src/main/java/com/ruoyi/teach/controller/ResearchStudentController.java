package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.ResearchStudent;
import com.ruoyi.teach.service.IResearchStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class ResearchStudentController extends TeachBaseController {

    private final IResearchStudentService service;

    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "StudentNo", required = false) String studentNo,
            @RequestParam(value = "StudentName", required = false) String studentName,
            @RequestParam(value = "Status", required = false) String status,
            @RequestParam(value = "pageNum", required = false) Integer pageNum,
            @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        startPage(pageNum, pageSize);
        return getPagedData(service.findByConditions(studentNo, studentName, status), pageNum, pageSize);
    }

    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("Id") Long id) {
        ResearchStudent obj = service.getById(id);
        return obj != null ? AjaxResult.success(obj) : AjaxResult.error("记录不存在");
    }

    @PostMapping("/add")
    public AjaxResult add(@RequestBody ResearchStudent student) {
        return service.add(student) > 0 ? AjaxResult.success("新增成功") : AjaxResult.error("新增失败");
    }

    @PostMapping("/update")
    public AjaxResult update(@RequestBody ResearchStudent student) {
        return service.update(student) > 0 ? AjaxResult.success("更新成功") : AjaxResult.error("更新失败");
    }

    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody Long id) {
        return service.deleteById(id) > 0 ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }
}
