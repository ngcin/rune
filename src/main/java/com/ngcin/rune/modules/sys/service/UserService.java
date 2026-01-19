package com.ngcin.rune.modules.sys.service;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.common.able.IService;
import com.ngcin.rune.modules.sys.dto.UserQuery;
import com.ngcin.rune.modules.sys.dto.UserRequest;
import com.ngcin.rune.modules.sys.dto.UserResponse;
import com.ngcin.rune.modules.sys.entity.User;

public interface UserService extends IService<User> {

    IPage<UserResponse> pageUsers(UserQuery query);

    UserResponse getUserDetail(Long id);

    boolean createUser(UserRequest request);

    boolean updateUser(Long id, UserRequest request);

    boolean updateUserStatus(Long id, Integer status);

    boolean resetPassword(Long id, String newPassword);

    boolean deleteUser(Long id);

    boolean checkUsernameExists(String username, Long excludeId);

    User getByUsername(String username);
}
