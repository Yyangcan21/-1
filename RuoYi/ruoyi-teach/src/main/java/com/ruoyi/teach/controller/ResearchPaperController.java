package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.teach.domain.entity.ResearchPaper;
import com.ruoyi.teach.service.IResearchPaperService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 科研成果论文 Controller
 * 接口路径: /ResearchPaper
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/ResearchPaper")
public class ResearchPaperController extends TeachBaseController {

    private final IResearchPaperService researchPaperService;

    /**
     * 查询论文列表（分页）
     * GET /ResearchPaper/list?pageNum=1&pageSize=20&title=xx
     */
    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "pageNum", required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", required = false, defaultValue = "10") Integer pageSize,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "author", required = false) String author,
            @RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "level", required = false) String level
    ) {
        startPage(pageNum, pageSize);
        List<ResearchPaper> list = researchPaperService.findByConditions(title, author, type, level);
        return getPagedData(list, pageNum, pageSize);
    }

    /**
     * 新增论文
     * POST /ResearchPaper/add
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody ResearchPaper paper) {
        LoginUser user = SecurityUtils.getLoginUser();
        paper.setCreateBy(user != null ? user.getUsername() : "admin");
        int rows = researchPaperService.addPaper(paper);
        return rows > 0 ? success(rows) : error("新增失败");
    }

    /**
     * 修改论文
     * POST /ResearchPaper/update
     */
    @PostMapping("/update")
    public AjaxResult update(@RequestBody ResearchPaper paper) {
        if (paper.getId() == null) {
            return error("id 不能为空");
        }
        LoginUser user = SecurityUtils.getLoginUser();
        paper.setUpdateBy(user != null ? user.getUsername() : "admin");
        int rows = researchPaperService.updatePaper(paper);
        return rows > 0 ? success(rows) : error("修改失败");
    }

    /**
     * 删除论文（软删除）
     * POST /ResearchPaper/delete
     * body: [1, 2, 3]
     */
    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return error("ids 不能为空");
        }
        int rows = researchPaperService.deleteByIds(ids);
        return success(rows);
    }

    /**
     * 根据ID查询论文详情
     * GET /ResearchPaper/getById?id=1
     */
    @GetMapping("/getById")
    public AjaxResult getById(@RequestParam Integer id) {
        ResearchPaper paper = researchPaperService.selectById(id);
        return paper != null ? success(paper) : error("论文不存在");
    }
}
