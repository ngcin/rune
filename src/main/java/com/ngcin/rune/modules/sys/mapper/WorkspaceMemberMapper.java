package com.ngcin.rune.modules.sys.mapper;

import com.ngcin.ems.mapper.BaseMapper;
import com.ngcin.ems.mapper.IPage;
import com.ngcin.ems.mapper.core.MapperConsts;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberResponse;
import com.ngcin.rune.modules.sys.entity.WorkspaceMember;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WorkspaceMemberMapper extends BaseMapper<WorkspaceMember> {

    List<WorkspaceMemberResponse> selectByPageQuery(@Param(MapperConsts.PAGE) IPage<WorkspaceMemberResponse> page, @Param("query") WorkspaceMemberQuery query);

    WorkspaceMemberResponse selectByWorkspaceIdAndUserId(@Param("workspaceId") Long workspaceId, @Param("userId") Long userId);

    int countByWorkspaceId(@Param("workspaceId") Long workspaceId);

    int removeMember(@Param("workspaceId") Long workspaceId, @Param("userId")Long userId);
}
