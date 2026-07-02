package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.ResearchPaper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ResearchPaperMapper {

    /**
     * 分页/条件查询论文列表
     */
    List<ResearchPaper> findByConditions(
            @Param("title") String title,
            @Param("author") String author,
            @Param("type") String type,
            @Param("level") String level
    );

    /**
     * 新增论文
     */
    int insertPaper(ResearchPaper paper);

    /**
     * 修改论文
     */
    int updatePaper(ResearchPaper paper);

    /**
     * 根据ID查询
     */
    ResearchPaper selectById(@Param("id") Integer id);

    /**
     * 批量删除（软删除）
     */
    int deleteByIds(@Param("ids") List<Integer> ids);
}
