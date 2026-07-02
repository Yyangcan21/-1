package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class ResearchCredit {
    @JsonProperty("Id")
    private Long id;

    @JsonProperty("StudentNo")
    private String studentNo;

    @JsonProperty("StudentName")
    private String studentName;

    @JsonProperty("PaperScore")
    private BigDecimal paperScore;

    @JsonProperty("ProjectScore")
    private BigDecimal projectScore;

    @JsonProperty("PatentScore")
    private BigDecimal patentScore;

    @JsonProperty("AwardScore")
    private BigDecimal awardScore;

    @JsonProperty("TotalScore")
    private BigDecimal totalScore;

    @JsonProperty("Year")
    private String year;

    @JsonProperty("Remark")
    private String remark;

    @JsonProperty("CreateBy")
    private String createBy;

    @JsonProperty("CreateTime")
    private Date createTime;

    @JsonProperty("UpdateBy")
    private String updateBy;

    @JsonProperty("UpdateTime")
    private Date updateTime;
}
