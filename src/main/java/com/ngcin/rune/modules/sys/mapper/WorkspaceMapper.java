package com.ngcin.rune.modules.sys.mapper;

import com.ngcin.ems.mapper.BaseMapper;
import com.ngcin.ems.mapper.IPage;
import com.ngcin.ems.mapper.core.MapperConsts;
import com.ngcin.rune.modules.sys.dto.WorkspaceQuery;
import com.ngcin.rune.modules.sys.entity.Workspace;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WorkspaceMapper extends BaseMapper<Workspace> {

    IPage<Workspace> selectByPageQuery(@Param(MapperConsts.PAGE) IPage<Workspace> page, @Param("query") WorkspaceQuery query);
}
