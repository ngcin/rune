package com.ngcin.rune.modules.sys.mapper;

import com.ngcin.ems.mapper.BaseMapper;
import com.ngcin.ems.mapper.IPage;
import com.ngcin.ems.mapper.core.MapperConsts;
import com.ngcin.rune.modules.sys.dto.UserQuery;
import com.ngcin.rune.modules.sys.dto.UserResponse;
import com.ngcin.rune.modules.sys.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    List<UserResponse> selectByPageQuery(@Param(MapperConsts.PAGE) IPage<UserResponse> page, @Param("query") UserQuery query);
}
