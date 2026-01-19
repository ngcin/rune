package com.ngcin.rune.modules.sys.entity;

import com.ngcin.ems.mapper.annotations.Deleted;
import com.ngcin.ems.mapper.annotations.Id;
import com.ngcin.ems.mapper.annotations.Table;
import com.ngcin.ems.mapper.core.IdType;
import com.ngcin.rune.common.able.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Table("sys_user")
public class User extends BaseEntity {

    private String username;

    private String password;

    private String email;

    private String phone;

    private String nickname;

    private String avatar;

    private Integer status;

    private String remark;
}
