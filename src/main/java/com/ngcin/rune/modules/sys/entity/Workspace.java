package com.ngcin.rune.modules.sys.entity;

import com.ngcin.ems.mapper.annotations.Table;
import com.ngcin.rune.common.able.BaseEntity;
import lombok.Data;

@Data
@Table("sys_workspace")
public class Workspace extends BaseEntity {
    private String name;
    private String description;
}
