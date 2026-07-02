package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.MixingPile;
import com.ruoyi.teach.service.IMixingPileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/device/mixingpile")
public class MixingPileController extends TeachBaseController {

    private final IMixingPileService service;

    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "PileCode", required = false) String pileCode,
            @RequestParam(value = "PileName", required = false) String pileName,
            @RequestParam(value = "Status", required = false) String status,
            @RequestParam(value = "pageNum", required = false) Integer pageNum,
            @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        startPage(pageNum, pageSize);
        return getPagedData(service.findByConditions(pileCode, pileName, status), pageNum, pageSize);
    }

    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("Id") Long id) {
        MixingPile obj = service.getById(id);
        return obj != null ? AjaxResult.success(obj) : AjaxResult.error("记录不存在");
    }

    @PostMapping("/add")
    public AjaxResult add(@RequestBody MixingPile pile) {
        return service.add(pile) > 0 ? AjaxResult.success("新增成功") : AjaxResult.error("新增失败");
    }

    @PostMapping("/update")
    public AjaxResult update(@RequestBody MixingPile pile) {
        return service.update(pile) > 0 ? AjaxResult.success("更新成功") : AjaxResult.error("更新失败");
    }

    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody Long id) {
        return service.deleteById(id) > 0 ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }
}
