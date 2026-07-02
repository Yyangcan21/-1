package com.ruoyi.teach.domain.entity;

import lombok.Data;

import java.util.Date;

/**
 * 科研成果论文实体
 */
@Data
public class ResearchPaper {

    private Integer id;

    /** 论文标题 */
    private String title;

    /** 作者 */
    private String author;

    /** 论文类型 */
    private String type;

    /** 编号 */
    private String code;

    /** 发表日期 */
    private Date publishDate;

    /** 期刊 */
    private String journal;

    /** 所属机构 */
    private String orgnization;

    /** 等级 */
    private String level;

    /** 创建人 */
    private String createBy;

    /** 更新人 */
    private String updateBy;

    /** 创建时间 */
    private Date createTime;

    /** 更新时间 */
    private Date updateTime;

    /** 删除时间 */
    private Date deleteTime;
}
