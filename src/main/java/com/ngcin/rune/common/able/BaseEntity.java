package com.ngcin.rune.common.able;

import com.ngcin.ems.mapper.annotations.Deleted;
import com.ngcin.ems.mapper.annotations.Id;
import com.ngcin.ems.mapper.core.IdType;
import lombok.Data;

import java.util.Date;

@Data
public class BaseEntity {
    @Id(type = IdType.SNOWFLAKE)
    private Long id;
    @Deleted()
    private Integer deleted;
    private Date createTime;
    private Date updateTime;
}
