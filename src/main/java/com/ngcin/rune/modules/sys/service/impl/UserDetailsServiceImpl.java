package com.ngcin.rune.modules.sys.service.impl;

import com.ngcin.rune.common.security.OathUserDetails;
import com.ngcin.rune.modules.sys.entity.User;
import com.ngcin.rune.modules.sys.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User queryUser = new User();
        queryUser.setUsername(username);
        User user = userMapper.selectOne(queryUser);

        if (user == null || user.getStatus() == 0 || user.getDeleted() == 1) {
            throw new UsernameNotFoundException("用户不存在或已被禁用");
        }

        return OathUserDetails.builder()
            .id(user.getId())
            .username(user.getUsername())
            .password(user.getPassword())
            .nickname(user.getNickname())
            .avatar(user.getAvatar())
            .authorities(Collections.emptyList())
            .accountNonExpired(true)
            .accountNonLocked(true)
            .credentialsNonExpired(true)
            .enabled(user.getStatus() == 1)
            .build();
    }
}
