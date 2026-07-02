package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class FalldownLocation {
    @JsonProperty("Id")
    private Long id;

    @JsonProperty("DeviceCode")
    private String deviceCode;

    @JsonProperty("Status")
    private String status;

    @JsonProperty("Lon")
    private BigDecimal lon;

    @JsonProperty("Lat")
    private BigDecimal lat;

    @JsonProperty("Remark")
    private String remark;

    @JsonProperty("UpdateTime")
    private Date updateTime;
}
