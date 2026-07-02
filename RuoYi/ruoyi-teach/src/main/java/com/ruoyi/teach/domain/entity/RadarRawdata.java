package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class RadarRawdata {
    @JsonProperty("Id")
    private Long id;

    @JsonProperty("DeviceCode")
    private String deviceCode;

    @JsonProperty("DataTime")
    private Date dataTime;

    @JsonProperty("RawValue")
    private String rawValue;

    @JsonProperty("DataType")
    private String dataType;

    @JsonProperty("SignalStrength")
    private BigDecimal signalStrength;

    @JsonProperty("Distance")
    private BigDecimal distance;

    @JsonProperty("Angle")
    private BigDecimal angle;

    @JsonProperty("Status")
    private String status;

    @JsonProperty("Remark")
    private String remark;

    @JsonProperty("CreateTime")
    private Date createTime;
}
