package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class MixingPile {
    @JsonProperty("Id")
    private Long id;

    @JsonProperty("PileCode")
    private String pileCode;

    @JsonProperty("PileName")
    private String pileName;

    @JsonProperty("Location")
    private String location;

    @JsonProperty("Depth")
    private BigDecimal depth;

    @JsonProperty("Diameter")
    private BigDecimal diameter;

    @JsonProperty("Status")
    private String status;

    @JsonProperty("StartTime")
    private Date startTime;

    @JsonProperty("EndTime")
    private Date endTime;

    @JsonProperty("Operator")
    private String operator;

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
