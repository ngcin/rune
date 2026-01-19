package com.ngcin.rune.modules.sys.mapper;

import com.ngcin.ems.mapper.BaseMapper;
import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.modules.sys.dto.UserQuery;
import com.ngcin.rune.modules.sys.dto.UserResponse;
import com.ngcin.rune.modules.sys.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    List<User> selectByPageQuery(IPage<User> page, UserQuery query);

    List<UserResponse.WorkspaceInfo> selectUserWorkspaces(@Param("userId") Long userId);

    List<Long> selectUserAccessibleWorkspaceIds(@Param("userId") Long userId);

    int insertUserWorkspace(@Param("userId") Long userId, @Param("workspaceId") Long workspaceId);

    int deleteUserWorkspaces(@Param("userId") Long userId);

    int deleteUserWorkspace(@Param("userId") Long userId, @Param("workspaceId") Long workspaceId);

    int batchInsertUserWorkspaces(@Param("userId") Long userId, @Param("workspaceIds") List<Long> workspaceIds);
}
