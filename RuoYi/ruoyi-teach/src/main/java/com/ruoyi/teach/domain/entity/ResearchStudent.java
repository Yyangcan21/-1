package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.Date;

@Data
public class ResearchStudent {
    @JsonProperty("Id")
    private Long id;

    @JsonProperty("StudentNo")
    private String studentNo;

    @JsonProperty("StudentName")
    private String studentName;

    @JsonProperty("Gender")
    private String gender;

    @JsonProperty("Major")
    private String major;

    @JsonProperty("Grade")
    private String grade;

    @JsonProperty("ResearchDir")
    private String researchDir;

    @JsonProperty("Supervisor")
    private String supervisor;

    @JsonProperty("Phone")
    private String phone;

    @JsonProperty("Email")
    private String email;

    @JsonProperty("Status")
    private String status;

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
