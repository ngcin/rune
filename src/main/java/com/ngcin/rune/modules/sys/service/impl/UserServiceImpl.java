package com.ngcin.rune.modules.sys.service.impl;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.common.able.PageQuery;
import com.ngcin.rune.common.able.ServiceImpl;
import com.ngcin.rune.modules.sys.dto.UserQuery;
import com.ngcin.rune.modules.sys.mapper.UserMapper;
import com.ngcin.rune.modules.sys.entity.User;
import com.ngcin.rune.modules.sys.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final UserMapper userMapper;

}
