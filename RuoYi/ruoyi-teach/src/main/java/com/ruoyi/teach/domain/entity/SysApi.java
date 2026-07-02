package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Date;

/**
 * sys_apis 表实体
 */
@Data
public class SysApi {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("path")
    private String path;

    @JsonProperty("description")
    private String description;

    @JsonProperty("apiGroup")
    private String apiGroup;

    @JsonProperty("method")
    private String method;

    @JsonProperty("create_time")
    private Date createTime;

    @JsonProperty("update_time")
    private Date updateTime;

    @JsonProperty("delete_time")
    private Date deleteTime;
}
