package com.ngcin.rune.modules.sys.service.impl;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.common.able.ServiceImpl;
import com.ngcin.rune.modules.sys.dto.UserQuery;
import com.ngcin.rune.modules.sys.dto.UserRequest;
import com.ngcin.rune.modules.sys.dto.UserResponse;
import com.ngcin.rune.modules.sys.mapper.UserMapper;
import com.ngcin.rune.modules.sys.entity.User;
import com.ngcin.rune.modules.sys.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    @Override
    public IPage<UserResponse> pageUsers(UserQuery query) {
        com.ngcin.ems.mapper.core.Page<User> page = new com.ngcin.ems.mapper.core.Page<>();
        page.setCurrent(query.getCurrent());
        page.setSize(query.getSize());
        IPage<User> userPage = userMapper.selectByPageQuery(page, query);
        long total = userMapper.selectCount(new User());
        List<UserResponse> userResponses = userPage.getRecords().stream()
                .map(this::convertToResponse)
                .toList();
        com.ngcin.ems.mapper.core.Page<UserResponse> resultPage = new com.ngcin.ems.mapper.core.Page<>();
        resultPage.setCurrent(query.getCurrent());
        resultPage.setSize(query.getSize());
        resultPage.setTotal(total);
        resultPage.setRecords(userResponses);
        return resultPage;
    }

    @Override
    public UserResponse getUserDetail(Long id) {
        User user = userMapper.getById(id);
        if (user == null || user.getDeleted() == 1) {
            return null;
        }
        return convertToResponse(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createUser(UserRequest request) {
        if (checkUsernameExists(request.getUsername(), null)) {
            throw new IllegalArgumentException("用户名已存在");
        }

        User user = new User();
        BeanUtils.copyProperties(request, user);
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        } else {
            user.setPassword(passwordEncoder.encode("123456"));
        }
        user.setStatus(request.getStatus() != null ? request.getStatus() : 1);

        int result = userMapper.insert(user);
        return result > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateUser(Long id, UserRequest request) {
        User existingUser = userMapper.getById(id);
        if (existingUser == null || existingUser.getDeleted() == 1) {
            throw new IllegalArgumentException("用户不存在");
        }

        if (checkUsernameExists(request.getUsername(), id)) {
            throw new IllegalArgumentException("用户名已存在");
        }

        User user = new User();
        user.setId(id);
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setNickname(request.getNickname());
        user.setAvatar(request.getAvatar());
        user.setStatus(request.getStatus());
        user.setRemark(request.getRemark());

        int result = userMapper.updateById(user);

        return result > 0;
    }

    @Override
    public boolean updateUserStatus(Long id, Integer status) {
        User user = new User();
        user.setId(id);
        user.setStatus(status);
        return userMapper.updateById(user) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean resetPassword(Long id, String newPassword) {
        User user = userMapper.getById(id);
        if (user == null || user.getDeleted() == 1) {
            throw new IllegalArgumentException("用户不存在");
        }

        User updateUser = new User();
        updateUser.setId(id);
        updateUser.setPassword(passwordEncoder.encode(newPassword));
        return userMapper.updateById(updateUser) > 0;
    }

    @Override
    public boolean deleteUser(Long id) {
        return userMapper.deleteById(id) > 0;
    }

    @Override
    public boolean checkUsernameExists(String username, Long excludeId) {
        User queryUser = new User();
        queryUser.setUsername(username);
        User existingUser = userMapper.selectOne(queryUser);
        if (existingUser == null) {
            return false;
        }
        return excludeId == null || !existingUser.getId().equals(excludeId);
    }

    @Override
    public User getByUsername(String username) {
        User queryUser = new User();
        queryUser.setUsername(username);
        return userMapper.selectOne(queryUser);
    }

    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        BeanUtils.copyProperties(user, response);
        return response;
    }
}
