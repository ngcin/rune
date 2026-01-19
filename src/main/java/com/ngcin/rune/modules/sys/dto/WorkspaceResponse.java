package com.ngcin.rune.modules.sys.dto;

import lombok.Data;

import java.util.Date;

@Data
public class WorkspaceResponse {

    private Long id;

    private String name;

    private String code;

    private String description;

    private Integer status;

    private Long createBy;

    private Date createTime;

    private Long updateBy;

    private Date updateTime;

    private Integer memberCount;
}
