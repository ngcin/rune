package com.ngcin.rune.modules.sys.mapper;

import com.ngcin.ems.mapper.BaseMapper;
import com.ngcin.ems.mapper.IPage;
import com.ngcin.ems.mapper.core.MapperConsts;
import com.ngcin.rune.modules.sys.dto.WorkspaceQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceResponse;
import com.ngcin.rune.modules.sys.entity.Workspace;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WorkspaceMapper extends BaseMapper<Workspace> {

    List<WorkspaceResponse> selectByQuery(WorkspaceQuery query);
}
