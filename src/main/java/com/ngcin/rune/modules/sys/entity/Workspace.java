package com.ngcin.rune.modules.sys.entity;

import com.ngcin.ems.mapper.annotations.Deleted;
import com.ngcin.ems.mapper.annotations.Id;
import com.ngcin.ems.mapper.annotations.Table;
import com.ngcin.ems.mapper.core.IdType;
import lombok.Data;

import java.util.Date;

@Data
@Table("sys_workspace")
public class Workspace {

    @Id(type = IdType.SNOWFLAKE)
    private Long id;

    private String name;

    private String code;

    private String description;

    private Integer status;

    private Long createBy;

    private Date createTime;

    private Long updateBy;

    private Date updateTime;

    @Deleted
    private Integer deleted;
}
