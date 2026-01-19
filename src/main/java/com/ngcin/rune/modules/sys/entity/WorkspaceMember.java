package com.ngcin.rune.modules.sys.entity;

import com.ngcin.ems.mapper.annotations.Id;
import com.ngcin.ems.mapper.annotations.Table;
import com.ngcin.ems.mapper.core.IdType;
import lombok.Data;

import java.util.Date;

@Data
@Table("sys_workspace_member")
public class WorkspaceMember {

    @Id(type = IdType.SNOWFLAKE)
    private Long id;

    private Long workspaceId;

    private Long userId;

    private String role;

    private Date createTime;
}
